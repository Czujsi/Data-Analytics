package org.example.data_sources.azure.connections;

import com.azure.storage.blob.BlobServiceClient;
import com.azure.storage.blob.BlobServiceClientBuilder;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.example.data_sources.DataSourceConnection;
import org.springframework.stereotype.Component;

//@Component
@RequiredArgsConstructor
public class AzureBlobStorageConnection {
    private final String connectionString;

//    public AzureBlobStorageConnection(String connectionString) {
//        this.connectionString = connectionString;
//    }


    public BlobServiceClient connect() throws Exception {
        return new BlobServiceClientBuilder()
                .connectionString(this.connectionString)
                .buildClient();
    }
}
