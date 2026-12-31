package com.example.bkhesaplayici;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        EditText edtboy = findViewById(R.id.edtboy);
        EditText edtKilo = findViewById(R.id.edtKilo);
        Button btnHesapla = findViewById(R.id.btnHesapla);
        TextView txtSonuc = findViewById(R.id.txtSonuc);
        TextView txtDurum = findViewById(R.id.txtDurum);
        EditText edtYas = findViewById(R.id.edtYas);

        btnHesapla.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String boy=edtboy.getText().toString();
                String kilo=edtKilo.getText().toString();
                String yas=edtYas.getText().toString();

                if(boy.isEmpty()||kilo.isEmpty() || yas.isEmpty()){
                    txtSonuc.setText("Lütfen değerleri giriniz");
                    return;
                }

                double boydegeri=Double.parseDouble(boy);
                double kilodegeri=Double.parseDouble(kilo);
                double yasdegeri=Double.parseDouble(yas);
                if(boydegeri<=0 || kilodegeri<=0){
                    txtSonuc.setText("Boy ve kilo değerini sıfır girmeyiniz");
                    return;
                }
                double boyMetresi=boydegeri/100;
                double sonuc=kilodegeri/(boyMetresi*boyMetresi);

                txtSonuc.setText(String.format("Sonuç: %.2f", sonuc));

                String durum;
                if (sonuc < 18.5) {
                    durum = "Zayıf";
                } else if (sonuc >= 18.5 && sonuc < 25) {
                    durum = "Normal (İdeal)";
                } else if (sonuc >= 25 && sonuc < 30) {
                    durum = "Fazla Kilolu";
                } else {
                    durum = "Obez";
                }
                txtDurum.setText("Durum: " + durum);
            }
        });
    }
}

