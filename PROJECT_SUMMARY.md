# Camel Sentiment Analysis - Project Summary

## Project Overview
A sentiment analysis application built with Apache Camel and Deep Java Library (DJL), using the DistilBERT model to analyze text sentiment.

## Key Technologies
- **Apache Camel 4.4.0**: Enterprise Integration Framework
- **DJL 0.28.0**: Deep Java Library for ML inference
- **PyTorch**: ML framework (CPU runtime)
- **DistilBERT**: Pre-trained sentiment analysis model
- **Java 21**: Programming language
- **Gradle**: Build tool

## Model Configuration
- **Model Family**: DistilBERT
- **Artifact ID**: `ai.djl.pytorch:distilbert:0.0.1`
- **Backbone**: distilbert
- **Dataset**: SST (Stanford Sentiment Treebank)
- **Application Type**: nlp/sentiment_analysis
- **DJL URI**: `djl:nlp/sentiment_analysis?artifactId=ai.djl.pytorch:distilbert:0.0.1&backbone=distilbert&dataset=sst`

## Project Structure
```
camel-sentiment-analysis/
├── src/main/java/com/example/sentimentanalysis/
│   ├── MainApp.java                          # Application entry point
│   ├── routes/
│   │   └── SentimentAnalysisRoutes.java      # Camel route for text processing
│   └── processor/
│       ├── ClassificationsFormatter.java     # Formats sentiment results
│       └── FallbackFormatter.java            # Handles unexpected outputs
├── src/main/resources/
│   └── application.properties                # Camel configuration
├── data/
│   ├── input/                                # Input text files
│   │   ├── sample-positive.txt               # Sample positive text
│   │   └── sample-negative.txt               # Sample negative text
│   ├── output/                               # Sentiment analysis results
│   └── analyzed/                             # Processed files archive
├── gradle/wrapper/                           # Gradle wrapper files
├── build.gradle                              # Project dependencies
├── settings.gradle                           # Gradle settings
├── gradlew.bat                              # Gradle wrapper script
├── build-and-run.bat                        # Build and run script
├── run.bat                                  # Run script
├── verify-setup.bat                         # Setup verification script
├── README.md                                # Main documentation
├── QUICKSTART.md                            # Quick start guide
└── PROJECT_SUMMARY.md                       # This file
```

## Components

### 1. MainApp.java
- Entry point for the application
- Configures and starts Apache Camel context
- Registers the sentiment analysis route

### 2. SentimentAnalysisRoutes.java
- Defines Camel route for text file processing
- Watches `data/input` folder for `.txt` files
- Reads file content and passes to DJL component
- Formats results and saves to `data/output`
- Moves processed files to `data/analyzed`

### 3. ClassificationsFormatter.java
- Formats DJL Classifications object into readable text
- Displays overall sentiment and confidence score
- Shows sentiment breakdown with percentages

### 4. FallbackFormatter.java
- Handles unexpected result types
- Provides debugging information

## Route Flow
1. **File Monitoring**: Watch `data/input` for `.txt` files
2. **File Reading**: Read text content from file
3. **DJL Inference**: Run sentiment analysis using DistilBERT
4. **Result Formatting**: Convert Classifications to text report
5. **Output Writing**: Save results to `data/output`
6. **File Archiving**: Move processed file to `data/analyzed`

## Dependencies

### Apache Camel
- `camel-core:4.4.0` - Core framework
- `camel-main:4.4.0` - Main application support
- `camel-file:4.4.0` - File component for watching folders
- `camel-djl:4.4.0` - DJL integration component

### DJL (Deep Java Library)
- `djl:api` - Core DJL API
- `pytorch-engine` - PyTorch inference engine
- `pytorch-model-zoo` - Pre-trained models
- `pytorch-native-cpu:2.1.1:win-x86_64` - PyTorch CPU runtime for Windows

### Logging
- `slf4j-simple:2.0.9` - Simple logging facade

## Usage

### Build and Run
```bash
# Verify setup
verify-setup.bat

# Build and run
build-and-run.bat

# Or separately
gradlew.bat build
gradlew.bat run
```

### Process Text Files
1. Place `.txt` files in `data/input`
2. Application automatically processes them
3. Results appear in `data/output`
4. Processed files move to `data/analyzed`

### Sample Output Format
```
Text File: sample.txt
Sentiment Analysis Results
==========================

Overall Sentiment: POSITIVE (Confidence: 98.45%)

Sentiment Breakdown:
  Positive: 98.45%
  Negative: 1.55%
```

## Features
- ✅ Automated text file monitoring
- ✅ DistilBERT-based sentiment analysis
- ✅ Detailed sentiment reports with confidence scores
- ✅ Automatic file archiving with timestamps
- ✅ Configurable logging
- ✅ Easy-to-use batch scripts for Windows

## Comparison with camel-image-classifier

| Feature | camel-image-classifier | camel-sentiment-analysis |
|---------|----------------------|-------------------------|
| **Model** | ResNet (MXNet) | DistilBERT (PyTorch) |
| **Task** | Image Classification | Sentiment Analysis |
| **Input** | .jpg/.jpeg files | .txt files |
| **Application** | cv/image_classification | nlp/sentiment_analysis |
| **Engine** | MXNet | PyTorch |
| **Output** | Top-5 image classes | Sentiment scores |

## Configuration

### application.properties
- `camel.main.name`: Application name
- `camel.main.duration-max-seconds`: Run duration (0 = infinite)
- `camel.main.shutdown-timeout`: Graceful shutdown timeout
- Logging levels for Camel and application packages

## First Run Notes
- Initial run downloads DistilBERT model (~250MB)
- Model is cached locally in `~/.djl.ai/` folder
- Requires internet connection for first download
- Subsequent runs use cached model (no download needed)

## Troubleshooting
- **Build fails**: Check Java 21+ installation
- **Model download fails**: Check internet connection
- **No output**: Verify input files are `.txt` format
- **Errors**: Check console logs for detailed error messages

## Future Enhancements
- Support for additional text formats (PDF, DOCX)
- Batch processing of multiple files
- REST API endpoint for on-demand analysis
- Custom model training integration
- Sentiment visualization dashboard
- Multi-language support

## License
Educational/demonstration project showcasing Apache Camel and DJL integration.

---
**Created**: January 2026  
**Version**: 1.0.0  
**Based on**: camel-image-classifier pattern
