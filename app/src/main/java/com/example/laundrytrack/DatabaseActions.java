package com.example.laundrytrack;
import java.util.List;

public interface DatabaseActions {
    void tambahData(LaundryOrder order);
    List<LaundryOrder> ambilSemuaData();
    void hapusData(int id);
}