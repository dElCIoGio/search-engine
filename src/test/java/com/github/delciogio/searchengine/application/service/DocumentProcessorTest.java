package com.github.delciogio.searchengine.application.service;

import com.github.delciogio.searchengine.application.ports.Indexer;
import com.github.delciogio.searchengine.application.ports.Storage;
import com.github.delciogio.searchengine.application.ports.Tokenizer;
import com.github.delciogio.searchengine.domain.Document;
import com.github.delciogio.searchengine.domain.DocumentMetadata;
import com.github.delciogio.searchengine.domain.Index;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DocumentProcessorTest {

    @Mock
    private Storage storage;
    @Mock
    private Indexer indexer;
    @Mock
    private Tokenizer tokenizer;

    private DocumentProcessor processor;

    @BeforeEach
    void setUp() {
        processor = new DocumentProcessor(storage, indexer, tokenizer);
    }

    @Test
    void saveDocument_shouldDelegateToStorageWithDocumentId() {
        Document doc = mock(Document.class);
        when(doc.getId()).thenReturn("doc-id");
        DocumentMetadata metadata = new DocumentMetadata(doc, 0.0);

        processor.saveDocument(metadata);

        verify(storage).saveDocument("doc-id", metadata);
    }

    @Test
    void saveDocument_shouldReturnTrue() {
        Document doc = mock(Document.class);
        when(doc.getId()).thenReturn("doc-id");
        DocumentMetadata metadata = new DocumentMetadata(doc, 0.0);

        boolean result = processor.saveDocument(metadata);

        assertTrue(result);
    }

    @Test
    void addDocument_shouldSaveDocumentToStorage() throws Exception {
        Document doc = mock(Document.class);
        when(doc.getId()).thenReturn("doc-id");
        when(tokenizer.tokenize(any())).thenReturn(List.of());
        when(indexer.index(any(), any())).thenReturn(new Index());
        when(storage.getIndexedTerms()).thenReturn(java.util.Collections.emptySet());

        processor.addDocument(doc);

        verify(storage).saveDocument(eq("doc-id"), any(DocumentMetadata.class));
    }

    @Test
    void addDocument_shouldInitializeDocumentMetadataWithZeroScore() throws Exception {
        Document doc = mock(Document.class);
        when(doc.getId()).thenReturn("doc-id");
        when(tokenizer.tokenize(any())).thenReturn(List.of());
        when(indexer.index(any(), any())).thenReturn(new Index());
        when(storage.getIndexedTerms()).thenReturn(java.util.Collections.emptySet());

        ArgumentCaptor<DocumentMetadata> captor = ArgumentCaptor.forClass(DocumentMetadata.class);

        processor.addDocument(doc);

        verify(storage).saveDocument(any(), captor.capture());
        assertEquals(0.0, captor.getValue().getScore());
        assertSame(doc, captor.getValue().getDocument());
    }
}
