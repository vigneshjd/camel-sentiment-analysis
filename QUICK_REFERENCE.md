# 🚀 QUICK REFERENCE - camel-sentiment-analysis

## ONE-LINE SUMMARY
Sentiment analysis application using Apache Camel + DJL + DistilBERT (PyTorch)

---

## QUICK START (3 STEPS)
```bash
cd "C:\Technical\Camel Workspace\camel-sentiment-analysis"
verify-setup.bat
build-and-run.bat
```

---

## MODEL INFO
```
Model:     DistilBERT
Artifact:  ai.djl.pytorch:distilbert:0.0.1
Backbone:  distilbert
Dataset:   sst
URI:       djl:nlp/sentiment_analysis?artifactId=ai.djl.pytorch:distilbert:0.0.1&backbone=distilbert&dataset=sst
```

---

## PROJECT STRUCTURE
```
src/main/java/com/example/sentimentanalysis/
├── MainApp.java                    # Entry point
├── routes/SentimentAnalysisRoutes  # Camel route
└── processor/                      # Formatters
    ├── ClassificationsFormatter
    └── FallbackFormatter

data/
├── input/     # Drop .txt files here
├── output/    # Results appear here
└── analyzed/  # Processed files
```

---

## COMMANDS
```bash
# Verify setup
verify-setup.bat

# Build only
gradlew.bat build

# Run only
gradlew.bat run

# Build + Run
build-and-run.bat

# Clean build
gradlew.bat clean build
```

---

## TEST IT
1. Drop a .txt file in `data/input/`
2. Watch console logs
3. Check `data/output/` for results
4. Find processed file in `data/analyzed/`

**Sample files already included:**
- `data/input/sample-positive.txt`
- `data/input/sample-negative.txt`

---

## DOCS
- **README.md** - Main docs
- **QUICKSTART.md** - Quick guide
- **INDEX.md** - Doc navigation
- **COMPLETION_REPORT.md** - Setup report

---

## DEPENDENCIES
- Apache Camel 4.4.0
- DJL 0.28.0
- PyTorch 2.1.1 (CPU)
- Java 21

---

## KEY FEATURES
✅ Auto file monitoring
✅ DistilBERT sentiment analysis
✅ Detailed reports with confidence
✅ Automatic archiving
✅ Windows batch scripts
✅ Complete documentation

---

## FIRST RUN
⚠️ Downloads ~250MB DistilBERT model
⚠️ Requires internet connection
✅ Model cached for future runs

---

## TROUBLESHOOTING
**Build fails?** → Check Java 21+: `java -version`
**No output?** → Check .txt format
**Errors?** → Check console logs

---

## BASED ON
Pattern from: **camel-image-classifier**
Adapted for: **NLP sentiment analysis**

---

**Status**: ✅ READY TO RUN
**Build**: ✅ SUCCESS
**Location**: `C:\Technical\Camel Workspace\camel-sentiment-analysis`
