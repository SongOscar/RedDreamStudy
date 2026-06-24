package com.example.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class PaginatedResult<T> {
    @SerializedName("rows") private List<T> rows;
    @SerializedName("records") private List<T> records;
    @SerializedName("total") private long total;

    public List<T> getRows() { return rows; }
    public List<T> getRecords() {
        return records != null ? records : rows;
    }
    public long getTotal() { return total; }
}
