# Search Engine

A Java search engine built with Spring Boot. It indexes user-submitted documents, tokenizes and normalizes text with Lucene, builds a TF-IDF inverted index, and ranks results using cosine similarity.

The project is intentionally structured around ports and adapters so the domain logic can stay separate from web controllers, storage, tokenization, and ranking implementations.

## Features

- Add and browse documents through a server-rendered web UI
- Tokenize text with Lucene's English analyzer
- Build an in-memory inverted index
- Calculate TF-IDF document weights
- Rank results with cosine similarity
- Keep search logic behind application ports
- Exercise the domain and storage behavior with tests

## Tech Stack

- Java 21
- Spring Boot 4
- Spring MVC
- Thymeleaf
- HTMX
- Tailwind CSS via CDN
- Apache Lucene
- Gradle
- JUnit

## Architecture

```text
src/main/java/com/github/delciogio/searchengine/
|-- application/
|   |-- ports/                 # Indexer, Storage, Tokenizer, Ranker, QueryProcessor
|   `-- service/               # DocumentProcessor, Searcher
|-- common/
|   `-- utils/                 # Shared utilities
|-- domain/                    # Document, Index, Posting, metadata, source types
|-- infrastructure/
|   |-- config/                # Spring configuration
|   |-- indexer/               # TF-IDF indexing implementation
|   |-- ranker/                # Cosine similarity ranker
|   |-- storage/               # In-memory storage adapter
|   `-- tokenizer/             # Lucene-backed tokenizer
`-- web/
    `-- controllers/           # Spring MVC controllers
```

## How It Works

1. A document is submitted with a title, body, source, and tags.
2. The tokenizer normalizes the document body and removes common English stop words.
3. The indexer stores term postings for each document.
4. TF-IDF weights are calculated so common terms have less influence.
5. Search queries are converted into vectors and ranked against document vectors.

## Getting Started

Prerequisite:

- Java 21 or newer

Build and test:

```bash
./gradlew build
./gradlew test
```

Run locally:

```bash
./gradlew bootRun
```

Then open:

```text
http://localhost:8080
```

On Windows PowerShell, use:

```powershell
.\gradlew.bat bootRun
```

## Project Status

Document ingestion, indexing, storage, and the basic web UI are in place. The project is still evolving around richer query execution, ranking behavior, and persistence beyond the in-memory adapter.

## Why I Built This

This project is a practical way to learn the internals behind search instead of only calling a hosted search API. It explores how tokenization, inverted indexes, TF-IDF, ranking, and application architecture fit together in a working Spring application.
