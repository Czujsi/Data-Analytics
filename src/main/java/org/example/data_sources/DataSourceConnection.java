package org.example.data_sources;

public interface DataSourceConnection<T> {
    T connect() throws Exception;
}
