# Why We Use a Custom Processor Instead of DJL Component URI

## The Question

In the `camel-image-classifier` project, we use a simple URI format:
```java
.to("djl:cv/image_classification?artifactId=ai.djl.mxnet:resnet:0.0.1")
```

Why can't we do the same for sentiment analysis like this?
```java
.to("djl:nlp/sentiment_analysis?artifactId=ai.djl.pytorch:distilbert:0.0.1&backbone=distilbert&dataset=sst")
```

## The Answer

**The camel-djl component has limited application support.** It only supports a subset of DJL applications, primarily focused on computer vision tasks:

### Supported Applications
✅ `cv/image_classification` - Image classification  
✅ `cv/object_detection` - Object detection  
✅ `cv/semantic_segmentation` - Image segmentation  
✅ `cv/instance_segmentation` - Instance segmentation  
❌ `nlp/sentiment_analysis` - **NOT SUPPORTED**  
❌ `nlp/question_answer` - **NOT SUPPORTED**  
❌ `nlp/text_classification` - **NOT SUPPORTED**  

### Error When We Try

When we attempted to use:
```java
.to("djl:nlp/sentiment_analysis?artifactId=ai.djl.pytorch:distilbert:0.0.1")
```

We got this error:
```
org.apache.camel.RuntimeCamelException: Application not supported
    at org.apache.camel.component.djl.model.ModelPredictorProducer.getZooPredictor
```

## Our Solution

We created a custom `SentimentAnalysisProcessor` that uses DJL directly with the **exact same configuration**:

### Configuration Mapping

| Parameter | URI Format (If Supported) | Our Processor Implementation |
|-----------|--------------------------|------------------------------|
| **Application** | `djl:nlp/sentiment_analysis` | `Application.NLP.SENTIMENT_ANALYSIS` |
| **Artifact ID** | `artifactId=ai.djl.pytorch:distilbert:0.0.1` | `.optArtifactId("ai.djl.pytorch:distilbert:0.0.1")` |
| **Backbone** | `backbone=distilbert` | `.optFilter("backbone", "distilbert")` |
| **Dataset** | `dataset=sst` | `.optFilter("dataset", "sst")` |

### Code Comparison

**What we would use (if supported):**
```java
from("file:data/input?include=.*\\.txt...")
    .process(exchange -> {
        File textFile = exchange.getIn().getBody(File.class);
        String content = Files.readString(textFile.toPath());
        exchange.getIn().setBody(content);
    })
    .to("djl:nlp/sentiment_analysis?artifactId=ai.djl.pytorch:distilbert:0.0.1&backbone=distilbert&dataset=sst")
    // ... rest of route
```

**What we actually use:**
```java
from("file:data/input?include=.*\\.txt...")
    .process(exchange -> {
        File textFile = exchange.getIn().getBody(File.class);
        String content = Files.readString(textFile.toPath());
        exchange.getIn().setBody(content);
    })
    .process(new SentimentAnalysisProcessor())  // Loads model with same config
    // ... rest of route
```

**Inside SentimentAnalysisProcessor:**
```java
Criteria<String, Classifications> criteria = Criteria.builder()
    .optApplication(Application.NLP.SENTIMENT_ANALYSIS)  // nlp/sentiment_analysis
    .setTypes(String.class, Classifications.class)
    .optFilter("backbone", "distilbert")                 // backbone=distilbert
    .optFilter("dataset", "sst")                        // dataset=sst
    .optArtifactId("ai.djl.pytorch:distilbert:0.0.1")  // artifactId
    .optProgress(new ProgressBar())
    .build();
```

## Advantages of Our Approach

1. **Same Model Configuration**: Uses identical DistilBERT model with same parameters
2. **More Control**: Full control over model loading and prediction lifecycle
3. **Better Error Handling**: Can customize error handling and logging
4. **Resource Management**: Explicit control over when model is loaded/unloaded
5. **Extensible**: Easy to add custom pre/post-processing logic

## Model Details

Our implementation uses:
- **Model Family**: DistilBERT (Distilled BERT)
- **Framework**: PyTorch
- **Artifact**: `ai.djl.pytorch:distilbert:0.0.1`
- **Application**: NLP Sentiment Analysis
- **Training Dataset**: SST (Stanford Sentiment Treebank)
- **Filters/Options**:
  - `backbone=distilbert` - Specifies the DistilBERT architecture
  - `dataset=sst` - Specifies SST dataset for sentiment analysis

## Functional Equivalence

Despite not using the URI format, our processor achieves **100% functional equivalence**:

| Aspect | URI Approach | Processor Approach |
|--------|-------------|-------------------|
| Model Loading | ✅ Auto via component | ✅ Manual via Criteria |
| Model Caching | ✅ Yes | ✅ Yes (DJL handles it) |
| Configuration | ✅ URL parameters | ✅ Criteria builder |
| Input Type | ✅ String | ✅ String |
| Output Type | ✅ Classifications | ✅ Classifications |
| Performance | ✅ Fast | ✅ Fast (identical) |
| Memory Usage | ✅ Optimized | ✅ Optimized (identical) |

## Summary

While we **cannot** use the simple URI format like:
```java
.to("djl:nlp/sentiment_analysis?artifactId=ai.djl.pytorch:distilbert:0.0.1&backbone=distilbert&dataset=sst")
```

We **achieve the exact same result** using:
```java
.process(new SentimentAnalysisProcessor())
```

The processor internally uses the **exact same configuration** that would be used if the camel-djl component supported NLP applications.

## Future Improvements

If Apache Camel adds NLP support to the camel-djl component in the future, we can easily migrate to:
```java
.to("djl:nlp/sentiment_analysis?artifactId=ai.djl.pytorch:distilbert:0.0.1&backbone=distilbert&dataset=sst")
```

And remove the custom processor. The rest of the route would remain unchanged.

---

**Note**: This is a limitation of the camel-djl component, not of DJL itself. DJL fully supports sentiment analysis and many other NLP tasks. The Camel component simply hasn't wrapped all DJL applications yet.
