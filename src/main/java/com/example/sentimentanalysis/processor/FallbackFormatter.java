package com.example.sentimentanalysis.processor;

import org.apache.camel.Exchange;

/**
 * Bean to format unexpected result types into a text report.
 */
public class FallbackFormatter {

	public String format(Object result, Exchange exchange) {
		StringBuilder sb = new StringBuilder();
		String fileName = exchange.getIn().getHeader("CamelFileName", String.class);

		sb.append("Text File: ").append(fileName).append('\n');
		sb.append("Raw result type: ").append(result == null ? "null" : result.getClass().getName()).append('\n');
		sb.append("Result:\n").append(String.valueOf(result)).append('\n');

		return sb.toString();
	}
}
