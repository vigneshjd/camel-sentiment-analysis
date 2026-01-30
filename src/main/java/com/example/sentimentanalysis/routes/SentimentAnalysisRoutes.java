package com.example.sentimentanalysis.routes;

import com.example.sentimentanalysis.processor.ClassificationsFormatter;
import com.example.sentimentanalysis.processor.FallbackFormatter;
import org.apache.camel.builder.RouteBuilder;

import java.io.File;
import java.nio.file.Files;

/**
 * Apache Camel routes for sentiment analysis.
 * Processes text files from input folder, runs sentiment analysis using DJL,
 * and writes results to output folder.
 */
public class SentimentAnalysisRoutes extends RouteBuilder {

    @Override
    public void configure() throws Exception {

        // Route to process text files from input folder
        from("file:data/input?include=.*\\.txt&noop=false&move=../analyzed/${date:now:yyyyMMdd-HHmmss}-${file:name}")
                .routeId("sentiment-analysis-route")
                .log("Processing text file: ${file:name}")

                // Read file content as String
                .process(exchange -> {
                    File textFile = exchange.getIn().getBody(File.class);
                    String content = Files.readString(textFile.toPath());
                    exchange.getIn().setBody(content);
                })

                // Run sentiment analysis using DJL component URI with lazy producer
                // lazyStartProducer=true allows route to start even if endpoint can't connect
                // Producer starts on first message, enabling error handling during routing
                .to("djl:nlp/sentiment_analysis?artifactId=ai.djl.pytorch:distilbert:0.0.1&lazyStartProducer=true")

                // Convert output to a text report using Camel choice/bean components
                .choice()
                    .when(body().isInstanceOf(ai.djl.modality.Classifications.class))
                        .bean(new ClassificationsFormatter(), "format")
                    .otherwise()
                        .bean(new FallbackFormatter(), "format")
                .end()

                .log("Sentiment analysis done for ${file:name}")

                // Write results to output folder
                .to("file:data/output?fileName=${date:now:yyyyMMdd-HHmmss}-${file:name.noext}-sentiment.txt")
                .log("Results saved to output folder");
    }
}
