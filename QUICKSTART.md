# Quick Start Guide - Camel Sentiment Analysis

## Overview
This project uses Apache Camel with DJL (Deep Java Library) and DistilBERT model to perform sentiment analysis on text files.

## Prerequisites
- Java 21+ installed
- Internet connection (for first run to download model)

## Steps to Run

### 1. Verify Your Setup
```bash
verify-setup.bat
```
This will:
- Check Java installation
- Verify project structure
- Create required folders
- Build the project

### 2. Start the Application
```bash
build-and-run.bat
```
OR run separately:
```bash
gradlew.bat build
gradlew.bat run
```

### 3. Test Sentiment Analysis

Create a test file `data/input/sample.txt` with content:
```
This is an amazing product! I absolutely love it!
```

The application will:
1. Detect the file in `data/input`
2. Analyze sentiment using DistilBERT
3. Generate results in `data/output`
4. Move processed file to `data/analyzed`

### 4. Check Results

Look in `data/output` for a file like `20260119-143025-sample-sentiment.txt`:
```
Text File: sample.txt
Sentiment Analysis Results
==========================

Overall Sentiment: POSITIVE (Confidence: 98.45%)

Sentiment Breakdown:
  Positive: 98.45%
  Negative: 1.55%
```

## How It Works

### Technology Stack
- **Apache Camel 4.4.0**: Integration framework for file watching and routing
- **DJL (Deep Java Library)**: ML inference framework
- **DistilBERT**: Pre-trained sentiment analysis model from PyTorch
- **Model**: `ai.djl.pytorch:distilbert:0.0.1` (SST dataset)

### Camel Route Flow
1. **File Component**: Monitors `data/input` for `.txt` files
2. **Processor**: Reads file content
3. **DJL Component**: Performs sentiment analysis
   - URI: `djl:nlp/sentiment_analysis?artifactId=ai.djl.pytorch:distilbert:0.0.1&backbone=distilbert&dataset=sst`
4. **Formatter**: Converts results to readable text
5. **File Component**: Writes results to `data/output`
6. **File Move**: Archives processed files to `data/analyzed`

## Model Information

- **Model Family**: DistilBERT
- **Model ID**: `ai.djl.pytorch:distilbert:0.0.1`
- **Backbone**: distilbert
- **Dataset**: SST (Stanford Sentiment Treebank)
- **Application Type**: nlp/sentiment_analysis
- **Framework**: PyTorch (CPU)

## Folder Structure

```
data/
├── input/       <- Place your .txt files here
├── output/      <- Sentiment analysis results appear here
└── analyzed/    <- Processed files are moved here
```

## Sample Test Cases

### Positive Sentiment
Create `data/input/positive.txt`:
```
This movie was fantastic! The acting was superb and I enjoyed every minute.
```

### Negative Sentiment
Create `data/input/negative.txt`:
```
This was a terrible experience. I'm very disappointed and would not recommend it.
```

### Neutral/Mixed Sentiment
Create `data/input/mixed.txt`:
```
The product works fine. Nothing special, but it does what it's supposed to do.
```

## Stopping the Application
Press `Ctrl+C` in the terminal window.

## Troubleshooting

**"Java not found"**
- Install Java 21+ and ensure it's in your PATH
- Verify: `java -version`

**Build fails**
- Check internet connection
- Delete `build` folder and retry
- Run: `gradlew.bat clean build`

**Model download issues**
- First run downloads ~250MB model
- Ensure stable internet connection
- Model is cached in `~/.djl.ai/` folder

**No output generated**
- Check the console for error messages
- Ensure files are plain `.txt` format
- Verify `data/input` folder exists

## Next Steps

1. **Process Multiple Files**: Add multiple `.txt` files to `data/input`
2. **Review Logs**: Check console output for processing details
3. **Examine Results**: Compare sentiment scores across different texts
4. **Customize**: Modify formatters in `src/main/java/.../processor/`

## Project Structure

```
src/main/java/com/example/sentimentanalysis/
├── MainApp.java                       # Application entry point
├── routes/
│   └── SentimentAnalysisRoutes.java   # Camel route definitions
└── processor/
    ├── ClassificationsFormatter.java  # Formats DJL Classifications
    └── FallbackFormatter.java         # Handles unexpected results
```

## Additional Resources

- [Apache Camel Documentation](https://camel.apache.org/manual/)
- [DJL Documentation](https://djl.ai/)
- [DistilBERT Model Info](https://huggingface.co/distilbert-base-uncased)
