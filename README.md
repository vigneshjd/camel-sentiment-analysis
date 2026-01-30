# Sentiment Analysis with Apache Camel and DJL

This project performs sentiment analysis on text files using Apache Camel and Deep Java Library (DJL) with the DistilBERT model.

## Features

- **Automated File Processing**: Watches `data/input` folder for new text files
- **Sentiment Analysis**: Uses DistilBERT model trained on SST dataset
- **Result Generation**: Creates detailed sentiment reports in `data/output`
- **File Organization**: Moves processed files to `data/analyzed` with timestamps

## Requirements

- Java 21 or higher
- Internet connection (for first-time model download)

## Project Structure

```
camel-sentiment-analysis/
├── src/main/java/com/example/sentimentanalysis/
│   ├── MainApp.java                    # Main application entry point
│   ├── routes/
│   │   └── SentimentAnalysisRoutes.java  # Camel route definitions
│   └── processor/
│       ├── ClassificationsFormatter.java # Formats sentiment results
│       └── FallbackFormatter.java       # Handles unexpected results
├── src/main/resources/
│   └── application.properties          # Configuration
├── data/
│   ├── input/                          # Place .txt files here
│   ├── output/                         # Sentiment analysis results
│   └── analyzed/                       # Processed files archive
├── build.gradle                        # Project dependencies
└── settings.gradle

```

## Quick Start

### 1. Verify Setup
```bash
verify-setup.bat
```

### 2. Run the Application
```bash
build-and-run.bat
```

Or build and run separately:
```bash
gradlew.bat build
gradlew.bat run
```

### 3. Process Text Files

1. Place your `.txt` files in the `data/input` folder
2. The application will automatically:
   - Detect new files
   - Perform sentiment analysis using DistilBERT
   - Generate results in `data/output`
   - Move processed files to `data/analyzed`

## Example

**Input file** (`data/input/review.txt`):
```
This product is absolutely amazing! I love it so much.
```

**Output file** (`data/output/20260119-143025-review-sentiment.txt`):
```
Text File: review.txt
Sentiment Analysis Results
==========================

Overall Sentiment: POSITIVE (Confidence: 98.45%)

Sentiment Breakdown:
  Positive: 98.45%
  Negative: 1.55%
```

## Technical Details

### Model Information
- **Model**: DistilBERT (Distilled BERT)
- **Framework**: PyTorch
- **Dataset**: SST (Stanford Sentiment Treebank)
- **Artifact**: `ai.djl.pytorch:distilbert:0.0.1`
- **Application Type**: `nlp/sentiment_analysis`

### Apache Camel Integration

**Important Note**: Unlike the `camel-image-classifier` project which uses a simple URI:
```java
.to("djl:cv/image_classification?artifactId=ai.djl.mxnet:resnet:0.0.1")
```

We **cannot** use a similar approach for sentiment analysis because the camel-djl component only supports computer vision applications, not NLP applications.

Instead, we use a custom `SentimentAnalysisProcessor` that loads the DJL model directly with the **exact same configuration**:
- **Model**: DistilBERT  
- **Artifact ID**: `ai.djl.pytorch:distilbert:0.0.1`  
- **Options**: `backbone=distilbert`, `dataset=sst`

For a detailed explanation, see **[WHY_CUSTOM_PROCESSOR.md](WHY_CUSTOM_PROCESSOR.md)**.

### Route Components
- **File Component**: Monitors `data/input` for new text files  
- **Custom Processor**: Runs DistilBERT sentiment analysis via DJL  
- **Formatters**: Convert Classifications to readable text reports  
- **File Component**: Saves results and archives processed files

### Dependencies
- Apache Camel 4.4.0
- DJL (Deep Java Library) 0.28.0
- PyTorch Engine with CPU support

## Stopping the Application

Press `Ctrl+C` in the terminal to stop the application gracefully.

## Troubleshooting

**Build Fails:**
- Ensure Java 21+ is installed: `java -version`
- Check internet connection for dependency downloads

**Model Download Issues:**
- First run requires downloading the DistilBERT model (~250MB)
- Ensure stable internet connection
- Model is cached locally after first download

**No Results Generated:**
- Verify input files are `.txt` format
- Check logs for error messages
- Ensure `data/input` folder exists and is readable

## License

This project is a demonstration of Apache Camel with DJL integration.
