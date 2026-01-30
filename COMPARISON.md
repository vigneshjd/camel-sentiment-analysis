# Comparison: camel-image-classifier vs camel-sentiment-analysis

## Side-by-Side Comparison

### Project Purpose
| camel-image-classifier | camel-sentiment-analysis |
|----------------------|-------------------------|
| Classify images using ResNet | Analyze text sentiment using DistilBERT |

### Input/Output
| Aspect | camel-image-classifier | camel-sentiment-analysis |
|--------|----------------------|-------------------------|
| **Input Type** | Image files (.jpg, .jpeg) | Text files (.txt) |
| **Input Processing** | Read as bytes (File → byte[]) | Read as String (File → String) |
| **Output Format** | Top-5 image classes with confidence | Sentiment labels with confidence |
| **Processed Folder** | data/classified | data/analyzed |

### Model Configuration
| Aspect | camel-image-classifier | camel-sentiment-analysis |
|--------|----------------------|-------------------------|
| **Model** | ResNet | DistilBERT |
| **Framework** | MXNet | PyTorch |
| **Model Artifact** | ai.djl.mxnet:resnet:0.0.1 | ai.djl.pytorch:distilbert:0.0.1 |
| **Application Type** | cv/image_classification | nlp/sentiment_analysis |
| **Dataset** | ImageNet (1000 classes) | SST (Stanford Sentiment Treebank) |
| **Model Size** | ~100MB | ~250MB |

### DJL Component URI
```java
// Image Classification
.to("djl:cv/image_classification?artifactId=ai.djl.mxnet:resnet:0.0.1")

// Sentiment Analysis
.to("djl:nlp/sentiment_analysis?artifactId=ai.djl.pytorch:distilbert:0.0.1&backbone=distilbert&dataset=sst")
```

### Dependencies
| Dependency Type | camel-image-classifier | camel-sentiment-analysis |
|----------------|----------------------|-------------------------|
| **DJL Engine** | ai.djl.mxnet:mxnet-engine | ai.djl.pytorch:pytorch-engine |
| **Model Zoo** | ai.djl.mxnet:mxnet-model-zoo | ai.djl.pytorch:pytorch-model-zoo |
| **Native Runtime** | mxnet-native-mkl:1.9.1:win-x86_64 | pytorch-native-cpu:2.1.1:win-x86_64 |

### Route Configuration

#### File Source Pattern
```java
// Image Classification
from("file:data/input?include=.*\\.(jpg|jpeg|JPG|JPEG)&noop=false&move=../classified/${date:now:yyyyMMdd-HHmmss}-${file:name}")

// Sentiment Analysis
from("file:data/input?include=.*\\.txt&noop=false&move=../analyzed/${date:now:yyyyMMdd-HHmmss}-${file:name}")
```

#### File Processing
```java
// Image Classification - Read as bytes
.process(exchange -> {
    File imageFile = exchange.getIn().getBody(File.class);
    exchange.getIn().setBody(Files.readAllBytes(imageFile.toPath()));
})

// Sentiment Analysis - Read as String
.process(exchange -> {
    File textFile = exchange.getIn().getBody(File.class);
    String content = Files.readString(textFile.toPath());
    exchange.getIn().setBody(content);
})
```

#### Output File Naming
```java
// Image Classification
.to("file:data/output?fileName=${date:now:yyyyMMdd-HHmmss}-${file:name.noext}.txt")

// Sentiment Analysis
.to("file:data/output?fileName=${date:now:yyyyMMdd-HHmmss}-${file:name.noext}-sentiment.txt")
```

### Result Formatters

#### ClassificationsFormatter
```java
// Image Classification
sb.append("Image: ").append(fileName).append('\n');
sb.append("Top Prediction: ").append(top.getClassName())
  .append(" (Confidence: ").append(String.format("%.2f%%", top.getProbability() * 100))
  .append(")\n\n");
sb.append("Top 5 predictions:\n");

// Sentiment Analysis
sb.append("Text File: ").append(fileName).append('\n');
sb.append("Sentiment Analysis Results\n");
sb.append("==========================\n\n");
sb.append("Overall Sentiment: ").append(top.getClassName().toUpperCase())
  .append(" (Confidence: ").append(String.format("%.2f%%", top.getProbability() * 100))
  .append(")\n\n");
sb.append("Sentiment Breakdown:\n");
```

#### Additional Formatters
| camel-image-classifier | camel-sentiment-analysis |
|----------------------|-------------------------|
| ClassificationsFormatter ✓ | ClassificationsFormatter ✓ |
| MapResultsFormatter ✓ | (not needed) |
| FallbackFormatter ✓ | FallbackFormatter ✓ |

### Package Structure
```
// Image Classification
com.example.imageclassifier
├── MainApp.java
├── routes
│   └── ImageClassificationRoutes.java
└── processor
    ├── ClassificationsFormatter.java
    ├── MapResultsFormatter.java
    └── FallbackFormatter.java

// Sentiment Analysis
com.example.sentimentanalysis
├── MainApp.java
├── routes
│   └── SentimentAnalysisRoutes.java
└── processor
    ├── ClassificationsFormatter.java
    └── FallbackFormatter.java
```

### Sample Input/Output

#### Image Classification
**Input**: `cat.jpg` (JPEG image)  
**Output**:
```
Image: cat.jpg
Top Prediction: tabby_cat (Confidence: 89.23%)

Top 5 predictions:
1. tabby_cat: 89.23%
2. egyptian_cat: 7.45%
3. tiger_cat: 2.12%
4. lynx: 0.89%
5. persian_cat: 0.31%
```

#### Sentiment Analysis
**Input**: `review.txt` (Text content: "This is amazing!")  
**Output**:
```
Text File: review.txt
Sentiment Analysis Results
==========================

Overall Sentiment: POSITIVE (Confidence: 98.45%)

Sentiment Breakdown:
  Positive: 98.45%
  Negative: 1.55%
```

### Performance Characteristics
| Aspect | camel-image-classifier | camel-sentiment-analysis |
|--------|----------------------|-------------------------|
| **First Run** | Downloads ResNet (~100MB) | Downloads DistilBERT (~250MB) |
| **Inference Speed** | Fast (image processing) | Very fast (text processing) |
| **Memory Usage** | Moderate | Light |
| **CPU Usage** | Medium-High | Low-Medium |

### Use Cases

#### Image Classification
- Product categorization
- Quality control inspection
- Wildlife identification
- Document type detection
- Medical imaging classification

#### Sentiment Analysis
- Customer review analysis
- Social media monitoring
- Support ticket prioritization
- Product feedback analysis
- Brand reputation monitoring

## Common Features

Both projects share:
- ✅ Apache Camel 4.4.0 framework
- ✅ DJL (Deep Java Library) integration
- ✅ File-based route pattern
- ✅ Automatic file monitoring
- ✅ Result formatting with multiple handlers
- ✅ Timestamp-based file archiving
- ✅ Configurable logging
- ✅ Windows batch scripts
- ✅ Comprehensive documentation
- ✅ Java 21 toolchain
- ✅ Gradle build system

## Architecture Pattern

Both projects follow the same architectural pattern:

```
Input Folder Monitoring
        ↓
File Detection & Reading
        ↓
Pre-processing (File → Model Input)
        ↓
DJL Inference (camel-djl component)
        ↓
Result Formatting (Classifications → Text)
        ↓
Output File Writing
        ↓
Source File Archiving (with timestamp)
```

## Key Differences Summary

1. **Domain**: Computer Vision vs Natural Language Processing
2. **Model**: ResNet (MXNet) vs DistilBERT (PyTorch)
3. **Input**: Images vs Text
4. **Processing**: Byte array vs String
5. **Output**: Multi-class classification vs Binary/Multi sentiment
6. **Formatters**: 3 formatters vs 2 formatters (no MapResultsFormatter needed)

## When to Use Which

### Use camel-image-classifier when:
- You need to classify visual content
- Working with image datasets
- Building computer vision pipelines
- Analyzing product photos
- Processing medical images

### Use camel-sentiment-analysis when:
- You need to analyze text sentiment
- Processing customer feedback
- Monitoring social media
- Analyzing reviews and comments
- Classifying support tickets

## Learning Path

1. **Start with**: camel-image-classifier (more visual, easier to validate)
2. **Move to**: camel-sentiment-analysis (text-based, different model type)
3. **Understand**: DJL component patterns and Camel integration
4. **Explore**: Other DJL applications and models
5. **Build**: Custom solutions combining both approaches

## Extension Ideas

### Combining Both Projects
- Multi-modal analysis (image + text)
- Product review system (photo + description)
- Social media analyzer (posts with images)
- Content moderation (images and comments)
- E-commerce insights (product photos + reviews)

---
**Note**: Both projects demonstrate the flexibility of Apache Camel's DJL component for different ML tasks using a consistent integration pattern.
