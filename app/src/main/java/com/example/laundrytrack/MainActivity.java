package com.example.laundrytrack;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {
    MyDatabaseHelper db;
    EditText inputNama, inputBerat;
    Button btnSimpan;
    RecyclerView rv;
    int idTerpilih = -1; // -1 berarti sedang tidak mengedit (Mode Tambah)

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new MyDatabaseHelper(this);
        inputNama = findViewById(R.id.inputNama);
        inputBerat = findViewById(R.id.inputBerat);
        btnSimpan = findViewById(R.id.btnSimpan);
        rv = findViewById(R.id.recyclerView);
        rv.setLayoutManager(new LinearLayoutManager(this));

        muatData();

        btnSimpan.setOnClickListener(v -> {
            String nama = inputNama.getText().toString();
            String beratStr = inputBerat.getText().toString();

            if (!nama.isEmpty() && !beratStr.isEmpty()) {
                double berat = Double.parseDouble(beratStr);
                int harga = (int) (berat * 7000);

                if (idTerpilih == -1) {
                    // MODE CREATE
                    db.tambahData(nama, berat, harga);
                    Toast.makeText(this, "Berhasil Simpan", Toast.LENGTH_SHORT).show();
                } else {
                    // MODE UPDATE
                    db.updateData(idTerpilih, nama, berat, harga);
                    Toast.makeText(this, "Berhasil Update", Toast.LENGTH_SHORT).show();
                    idTerpilih = -1; // Kembalikan ke mode tambah
                    btnSimpan.setText("SIMPAN PESANAN");
                }

                inputNama.setText("");
                inputBerat.setText("");
                muatData();
            }
        });
    }

    private void muatData() {
        LaundryAdapter adapter = new LaundryAdapter(db.ambilSemuaData(), new LaundryAdapter.OnItemClickListener() {
            @Override
            public void onDeleteClick(int id) {
                db.hapusData(id); // MODE DELETE
                muatData();
            }

            @Override
            public void onItemClick(LaundryOrder order) {
                // MODE EDIT (Klik item untuk pindah ke form input)
                idTerpilih = order.getId();
                inputNama.setText(order.getNamaPelanggan());
                inputBerat.setText(String.valueOf(order.getBerat()));
                btnSimpan.setText("UPDATE DATA");
            }
        });
        rv.setAdapter(adapter);
    }
}