package com.github.delciogio.searchengine.infrastructure.storage;

import com.github.delciogio.searchengine.domain.Document;
import com.github.delciogio.searchengine.domain.DocumentMetadata;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class MemoryStorageTest {

    private MemoryStorage storage;

    @BeforeEach
    void setUp() {
        storage = new MemoryStorage();
    }

    private DocumentMetadata metadataWithId(String id) {
        Document doc = mock(Document.class);
        when(doc.getId()).thenReturn(id);
        return new DocumentMetadata(doc, 0.0);
    }

    @Test
    void saveDocument_shouldStoreAndRetrieveDocument() {
        Document doc = mock(Document.class);
        when(doc.getId()).thenReturn("id-1");
        DocumentMetadata metadata = new DocumentMetadata(doc, 0.0);

        storage.saveDocument("id-1", metadata);

        assertSame(doc, storage.getDocument("id-1"));
    }

    @Test
    void saveDocument_shouldIncrementDocumentCount() {
        assertEquals(0, storage.getDocumentCount());

        storage.saveDocument("id-1", metadataWithId("id-1"));

        assertEquals(1, storage.getDocumentCount());
    }

    @Test
    void saveDocument_shouldStoreMultipleDocuments() {
        storage.saveDocument("id-1", metadataWithId("id-1"));
        storage.saveDocument("id-2", metadataWithId("id-2"));
        storage.saveDocument("id-3", metadataWithId("id-3"));

        assertEquals(3, storage.getDocumentCount());
    }

    @Test
    void saveDocument_shouldOverwriteDocumentWithSameId() {
        Document first = mock(Document.class);
        when(first.getId()).thenReturn("shared-id");
        Document second = mock(Document.class);
        when(second.getId()).thenReturn("shared-id");

        storage.saveDocument("shared-id", new DocumentMetadata(first, 0.0));
        storage.saveDocument("shared-id", new DocumentMetadata(second, 0.0));

        assertEquals(1, storage.getDocumentCount());
        assertSame(second, storage.getDocument("shared-id"));
    }

    @Test
    void updateDocumentScore_shouldModifyScoreOfSavedDocument() {
        Document doc = mock(Document.class);
        when(doc.getId()).thenReturn("id-1");
        DocumentMetadata metadata = new DocumentMetadata(doc, 0.0);
        storage.saveDocument("id-1", metadata);

        storage.updateDocumentScore("id-1", 0.85);

        assertEquals(0.85, metadata.getScore());
    }
}
