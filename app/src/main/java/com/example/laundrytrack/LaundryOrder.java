package com.example.laundrytrack;

public class LaundryOrder {
    private int id;
    private String namaPelanggan;
    private double berat;
    private int harga;

    // Constructor
    public LaundryOrder(int id, String namaPelanggan, double berat, int harga) {
        this.id = id;
        this.namaPelanggan = namaPelanggan;
        this.berat = berat;
        this.harga = harga;
    }

    // Getter (Penting agar Adapter bisa mengambil data)
    public int getId() { return id; }
    public String getNamaPelanggan() { return namaPelanggan; }
    public double getBerat() { return berat; }
    public int getHarga() { return harga; }
}