# SearchEngine

A document search engine built with Spring Boot and Java 21 that indexes documents using TF-IDF and ranks results with cosine similarity. Follows hexagonal architecture (ports and adapters).

## Prerequisites

- Java 21+

## Getting Started

```bash
# Build the project
./gradlew build

# Run the application (starts on http://localhost:8080)
./gradlew bootRun

# Run tests
./gradlew test
```

## Tech Stack

- **Spring Boot 4.0.2** with Spring MVC
- **Apache Lucene 9.9.2** for text analysis (English stop words, stemming)
- **Thymeleaf** with layout dialect for server-side rendering
- **Tailwind CSS** (CDN) + **HTMX** for the frontend

## Architecture

The project follows hexagonal architecture, separating domain logic from infrastructure concerns.

```
com.github.delciogio.searchengine
├── domain/              # Core domain objects (Document, Index, Posting)
├── application/
│   ├── ports/           # Interfaces (Indexer, Storage, Tokenizer, Ranker, QueryProcessor)
│   └── service/         # Business logic (DocumentProcessor, Searcher)
├── infrastructure/      # Port implementations
│   ├── indexer/         # TFIDFIndexer
│   ├── ranker/          # CosineSimilarityRanker
│   ├── storage/         # MemoryStorage
│   └── tokenizer/       # DefaultTokenizer (Lucene EnglishAnalyzer)
├── web/controllers/     # Spring MVC controllers
└── common/utils/        # Utilities
```

## How It Works

1. **Tokenization** — Documents are lowercased, stripped of punctuation, and filtered through Lucene's `EnglishAnalyzer` to remove stop words.
2. **Indexing** — The `TFIDFIndexer` builds an inverted index mapping terms to postings (document ID + term frequency).
3. **Scoring** — TF-IDF norms are computed for each document: `score = sqrt(sum((tf-weight * idf)^2))`.
4. **Ranking** — Results are ranked using cosine similarity between the query vector and document vectors.

## Domain Model

| Class | Description |
|---|---|
| `Document` | Title, body, source (WEB/NOTES/DOCS), tags |
| `Index` | In-memory inverted index (`Map<String, List<Posting>>`) |
| `Posting` | Term, document ID, term frequency |
| `DocumentMetadata` | Document with its computed TF-IDF norm score |

## Status

Document ingestion and indexing are functional. Search query execution (`Searcher`, `QueryProcessor`, `CosineSimilarityRanker`) is still in progress.