package org.example.data_sources;

import com.azure.storage.blob.BlobServiceClient;
import com.azure.storage.blob.BlobServiceClientBuilder;
import org.example.data_sources.azure.connections.AzureBlobStorageConnection;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AzureBlobStorageConnectionTest {
    private final String EXAMPLE_CONNECTION_STRING = "example-connection-string";

    @Mock
    private BlobServiceClientBuilder mockBuilder;

    @Mock
    private BlobServiceClient mockClient;

    @BeforeEach
    void setUp() {
//        when(mockBuilder.connectionString(EXAMPLE_CONNECTION_STRING)).thenReturn(mockBuilder);
        when(mockBuilder.buildClient()).thenReturn(mockClient);
    }

    @Test
    void connectShouldReturnBlobServiceClient() throws Exception {
        AzureBlobStorageConnection azureBlobStorageConnection = new AzureBlobStorageConnection(EXAMPLE_CONNECTION_STRING);

        try (var mocked = mockStatic(BlobServiceClientBuilder.class)) {
//            mocked.when(BlobServiceClientBuilder::new).thenReturn(mockBuilder);

            BlobServiceClient result = azureBlobStorageConnection.connect();

            verify(mockBuilder).connectionString(EXAMPLE_CONNECTION_STRING);
            verify(mockBuilder).buildClient();
            assertThat(result)
                    .isNotNull()
                    .isEqualTo(mockClient)
                    .isInstanceOf(BlobServiceClient.class);
        }
    }
}