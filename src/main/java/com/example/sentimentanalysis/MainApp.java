package com.example.sentimentanalysis;

import com.example.sentimentanalysis.routes.SentimentAnalysisRoutes;
import org.apache.camel.main.Main;

public class MainApp {

    public static void main(String[] args) throws Exception {
        System.out.println("=================================================");
        System.out.println("Sentiment Analysis with Apache Camel and DJL");
        System.out.println("Using DistilBERT model");
        System.out.println("=================================================");

        // Create and configure Camel Main
        Main main = new Main();

        // Add routes
        main.configure().addRoutesBuilder(new SentimentAnalysisRoutes());

        // Start Camel
        System.out.println("\nStarting Apache Camel...");
        System.out.println("Watching folder: data/input");
        System.out.println("Output folder: data/output");
        System.out.println("Press Ctrl+C to stop\n");

        main.run();
    }
}
