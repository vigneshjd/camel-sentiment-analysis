# Camel Sentiment Analysis - Documentation Index

Welcome to the **camel-sentiment-analysis** project! This index helps you find the right documentation for your needs.

## 📚 Documentation Files

### Getting Started
1. **[README.md](README.md)** - Main project documentation
   - Overview and features
   - Requirements
   - Quick start guide
   - Project structure
   - Technical details
   - Troubleshooting

2. **[QUICKSTART.md](QUICKSTART.md)** - Step-by-step quick start guide
   - Prerequisites checklist
   - Running instructions
   - Testing examples
   - Sample test cases
   - Troubleshooting tips

3. **[SETUP_VERIFICATION.md](SETUP_VERIFICATION.md)** - Setup verification report
   - Build status confirmation
   - Project structure checklist
   - Configuration details
   - Success criteria verification

### Technical Documentation
4. **[PROJECT_SUMMARY.md](PROJECT_SUMMARY.md)** - Technical project overview
   - Architecture details
   - Component descriptions
   - Dependencies breakdown
   - Route flow diagrams
   - Configuration reference

5. **[COMPARISON.md](COMPARISON.md)** - Comparison with camel-image-classifier
   - Side-by-side feature comparison
   - URI configuration differences
   - Model and framework differences
   - Use case recommendations
   - Extension ideas

6. **[WHY_CUSTOM_PROCESSOR.md](WHY_CUSTOM_PROCESSOR.md)** - Why we use a custom processor
   - Camel-DJL component limitations
   - Supported vs unsupported applications
   - Functional equivalence explanation
   - Model configuration mapping
   - URI format comparison

## 🚀 Quick Navigation

### I want to...

#### ...understand what this project does
→ Read **[README.md](README.md)** (Overview section)

#### ...run the application quickly
→ Follow **[QUICKSTART.md](QUICKSTART.md)** (Steps 1-4)

#### ...understand the technical architecture
→ Read **[PROJECT_SUMMARY.md](PROJECT_SUMMARY.md)** (Components and Route Flow)

#### ...compare with image classification project
→ Read **[COMPARISON.md](COMPARISON.md)** (Full comparison table)

#### ...verify the setup is correct
→ Check **[SETUP_VERIFICATION.md](SETUP_VERIFICATION.md)** (Build status)

#### ...troubleshoot issues
→ See **[README.md](README.md)** (Troubleshooting section) or **[QUICKSTART.md](QUICKSTART.md)** (Troubleshooting tips)

#### ...understand the model configuration
→ See **[PROJECT_SUMMARY.md](PROJECT_SUMMARY.md)** (Model Configuration section)

## 📁 Project Files

### Source Code
```
src/main/java/com/example/sentimentanalysis/
├── MainApp.java                          # Application entry point
├── routes/
│   └── SentimentAnalysisRoutes.java      # Camel route definitions
└── processor/
    ├── ClassificationsFormatter.java     # Formats sentiment results
    └── FallbackFormatter.java            # Handles unexpected outputs
```

### Configuration
```
src/main/resources/
└── application.properties                # Camel and logging configuration
```

### Build Files
```
build.gradle                              # Project dependencies
settings.gradle                           # Gradle settings
gradlew.bat                              # Gradle wrapper
```

### Batch Scripts
```
build-and-run.bat                        # Build and run the application
run.bat                                  # Run the application
verify-setup.bat                         # Verify project setup
```

### Data Folders
```
data/
├── input/                                # Place .txt files here
│   ├── sample-positive.txt               # Sample positive text
│   └── sample-negative.txt               # Sample negative text
├── output/                               # Sentiment analysis results
└── analyzed/                             # Processed files archive
```

## 🎯 Common Tasks

### First-Time Setup
1. Read [README.md](README.md) - Overview
2. Run `verify-setup.bat`
3. Follow [QUICKSTART.md](QUICKSTART.md)

### Running the Application
```bash
# Option 1: Build and run
build-and-run.bat

# Option 2: Just run
run.bat

# Option 3: Gradle command
gradlew.bat run
```

### Testing Sentiment Analysis
1. Place a `.txt` file in `data/input/`
2. Watch the console logs
3. Check results in `data/output/`
4. Find processed files in `data/analyzed/`

### Understanding the Code
1. Start with `MainApp.java` - Entry point
2. Read `SentimentAnalysisRoutes.java` - Route logic
3. Check formatters in `processor/` package
4. Review `application.properties` - Configuration

## 🔧 Configuration Reference

### Model Settings
- **Model**: DistilBERT
- **Artifact**: `ai.djl.pytorch:distilbert:0.0.1`
- **Backbone**: distilbert
- **Dataset**: sst
- **Application**: nlp/sentiment_analysis

### Route Settings
- **Input**: `data/input` (monitors .txt files)
- **Output**: `data/output` (sentiment reports)
- **Archive**: `data/analyzed` (processed files)

### Application Settings
See `src/main/resources/application.properties`:
- Camel main configuration
- Logging levels
- Shutdown timeout

## 📖 Learning Resources

### Understanding the Stack
1. **Apache Camel**: [camel.apache.org](https://camel.apache.org/)
2. **DJL**: [djl.ai](https://djl.ai/)
3. **DistilBERT**: [Hugging Face](https://huggingface.co/distilbert-base-uncased)

### Related Projects
- **camel-image-classifier**: Image classification with ResNet
- See [COMPARISON.md](COMPARISON.md) for differences

## 🆘 Getting Help

### Troubleshooting
1. Check [README.md](README.md) - Troubleshooting section
2. Check [QUICKSTART.md](QUICKSTART.md) - Troubleshooting tips
3. Review console logs for error messages
4. Verify Java 21+ is installed: `java -version`

### Common Issues
- **Build fails**: Check Java version and internet connection
- **Model download fails**: Ensure stable internet connection
- **No output**: Verify input files are `.txt` format
- **Errors**: Check console logs for details

## 📊 Project Status

✅ **Project**: Fully setup and verified  
✅ **Build**: Successful (6/6 tasks)  
✅ **Dependencies**: All resolved  
✅ **Documentation**: Complete  
✅ **Sample Files**: Included  
✅ **Ready**: Yes  

## 🗂️ File Index

| File | Purpose | When to Read |
|------|---------|--------------|
| README.md | Main documentation | First visit |
| QUICKSTART.md | Quick start guide | Want to run quickly |
| PROJECT_SUMMARY.md | Technical overview | Need technical details |
| COMPARISON.md | Compare with image classifier | Understanding differences |
| WHY_CUSTOM_PROCESSOR.md | Why not URI format | Understanding implementation |
| SETUP_VERIFICATION.md | Setup confirmation | Verify installation |
| INDEX.md | This file | Finding documentation |

## 📝 Version Information

- **Project Version**: 1.0.0
- **Apache Camel**: 4.4.0
- **DJL**: 0.28.0
- **PyTorch**: 2.1.1
- **Java**: 21
- **Gradle**: 8.14.3

---

**Start Here**: [README.md](README.md) → [QUICKSTART.md](QUICKSTART.md)

**Created**: January 2026  
**Last Updated**: January 19, 2026
