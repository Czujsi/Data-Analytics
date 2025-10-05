package org.example.data_sources;

public interface DataDownloader<T> {
    T downloadData() throws Exception;
}
