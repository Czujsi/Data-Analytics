package org.example.data_sources.azure.downloaders;

import com.azure.storage.blob.BlobContainerClient;
import com.azure.storage.blob.BlobServiceClient;
import lombok.AllArgsConstructor;
import org.example.data_sources.DataDownloader;
import org.example.data_sources.DataSourceConnection;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.List;

@Component
public class AzureBlobStorageDownloader implements DataDownloader<List<File>> {
    private final DataSourceConnection<BlobServiceClient> dataSourceConnection;
    private final String containerName;

    public AzureBlobStorageDownloader(DataSourceConnection<BlobServiceClient> dataSourceConnection, String containerName) {
        this.dataSourceConnection = dataSourceConnection;
        this.containerName = containerName;
    }

    @Override
    public List<File> downloadData() throws Exception {
        BlobServiceClient client = dataSourceConnection.connect();
        BlobContainerClient containerClient = client.getBlobContainerClient(containerName);

        containerClient.listBlobs().forEach(blobItem -> {
            try {
                containerClient.getBlobClient(blobItem.getName())
                        .downloadToFile("downloads/" + blobItem.getName());
                System.out.println("Downloaded: " + blobItem.getName());
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        return null;
    }
}
