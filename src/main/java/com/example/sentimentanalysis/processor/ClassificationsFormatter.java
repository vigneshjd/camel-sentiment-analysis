package com.example.sentimentanalysis.processor;

import ai.djl.modality.Classifications;
import org.apache.camel.Exchange;

import java.util.List;

/**
 * Bean to format DJL Classifications object into a text report for sentiment
 * analysis.
 */
public class ClassificationsFormatter {

	public String format(Classifications classifications, Exchange exchange) {
		StringBuilder sb = new StringBuilder();
		String fileName = exchange.getIn().getHeader("CamelFileName", String.class);

		sb.append("Text File: ").append(fileName).append('\n');
		sb.append("Sentiment Analysis Results\n");
		sb.append("==========================\n\n");

		List<Classifications.Classification> allResults = classifications.topK();

		if (!allResults.isEmpty()) {
			Classifications.Classification top = allResults.get(0);
			sb.append("Overall Sentiment: ").append(top.getClassName().toUpperCase()).append(" (Confidence: ")
					.append(String.format("%.2f%%", top.getProbability() * 100)).append(")\n\n");
		}

		sb.append("Sentiment Breakdown:\n");
		for (int i = 0; i < allResults.size(); i++) {
			Classifications.Classification c = allResults.get(i);
			sb.append(String.format("  %s: %.2f%%\n", c.getClassName(), c.getProbability() * 100));
		}

		return sb.toString();
	}
}
