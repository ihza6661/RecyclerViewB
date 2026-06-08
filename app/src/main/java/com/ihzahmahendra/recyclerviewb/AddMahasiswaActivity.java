package com.ihzahmahendra.recyclerviewb;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.Calendar;

import cz.msebera.android.httpclient.Header;

public class AddMahasiswaActivity extends AppCompatActivity {

    private TextInputEditText etNim, etNama, etTempatLahir, etTanggalLahir, etAlamat, etTahunMasuk;
    private Spinner spinnerJP;
    private RadioGroup rgJenisKelamin, rgStatusNikah;
    private Button btnSimpan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_mahasiswa);

        etNim = findViewById(R.id.etNim);
        etNama = findViewById(R.id.etNama);
        etTempatLahir = findViewById(R.id.etTempatLahir);
        etTanggalLahir = findViewById(R.id.etTanggalLahir);
        etAlamat = findViewById(R.id.etAlamat);
        spinnerJP = findViewById(R.id.spinnerJP);
        etTahunMasuk = findViewById(R.id.etTahunMasuk);
        rgJenisKelamin = findViewById(R.id.rgJenisKelamin);
        rgStatusNikah = findViewById(R.id.rgStatusNikah);
        btnSimpan = findViewById(R.id.btnSimpan);

        // Setup Spinner
        String[] jpOptions = {"TI", "SI"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, jpOptions);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerJP.setAdapter(adapter);

        etTanggalLahir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePicker();
            }
        });

        btnSimpan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                simpanData();
            }
        });
    }

    private void showDatePicker() {
        final Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                        String date = year + "-" + String.format("%02d", (monthOfYear + 1)) + "-" + String.format("%02d", dayOfMonth);
                        etTanggalLahir.setText(date);
                    }
                }, year, month, day);
        datePickerDialog.show();
    }

    private void simpanData() {
        String nim = etNim.getText().toString().trim();
        String nama = etNama.getText().toString().trim();
        String tempatLahir = etTempatLahir.getText().toString().trim();
        String tanggalLahir = etTanggalLahir.getText().toString().trim();
        String alamat = etAlamat.getText().toString().trim();
        String jp = spinnerJP.getSelectedItem().toString();
        String tahunMasuk = etTahunMasuk.getText().toString().trim();

        int selectedJkId = rgJenisKelamin.getCheckedRadioButtonId();
        String jenisKelamin = "";
        if (selectedJkId != -1) {
            RadioButton rb = findViewById(selectedJkId);
            jenisKelamin = rb.getText().toString();
        }

        int selectedStatusId = rgStatusNikah.getCheckedRadioButtonId();
        String statusNikah = "";
        if (selectedStatusId != -1) {
            RadioButton rb = findViewById(selectedStatusId);
            statusNikah = rb.getText().toString();
        }

        if (nim.isEmpty() || nama.isEmpty()) {
            Toast.makeText(this, "NIM dan Nama harus diisi", Toast.LENGTH_SHORT).show();
            return;
        }

        String url = "https://stmikpontianak.cloud/011100862/tambahMahasiswa.php";
        RequestParams params = new RequestParams();
        params.put("nim", nim);
        params.put("nama", nama);
        params.put("jenisKelamin", jenisKelamin);
        params.put("tempatLahir", tempatLahir);
        params.put("tanggalLahir", tanggalLahir);
        params.put("statusPernikahan", statusNikah);
        params.put("alamat", alamat);
        params.put("jp", jp);
        params.put("tahunMasuk", tahunMasuk);

        Log.d("ADD_DATA", "Sending to: " + url + "?" + params.toString());

        AsyncHttpClient client = new AsyncHttpClient();
        client.get(url, params, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                String response = new String(responseBody);
                Log.d("ADD_DATA", "Success: " + response);
                try {
                    JSONObject jsonObject = new JSONObject(response);
                    String status = jsonObject.getString("status");
                    String message = jsonObject.getString("message");
                    
                    if (status.equals("ok")) {
                        showSuccessDialog(nama, nim);
                    } else {
                        Toast.makeText(AddMahasiswaActivity.this, message, Toast.LENGTH_SHORT).show();
                    }
                } catch (JSONException e) {
                    Log.e("ADD_DATA", "JSON Error: " + e.getMessage());
                    Toast.makeText(AddMahasiswaActivity.this, "Response: " + response, Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                String errorMsg = error.getMessage();
                if (responseBody != null) {
                    errorMsg += " | Response: " + new String(responseBody);
                }
                Log.e("ADD_DATA", "Failure: " + statusCode + " | " + errorMsg);
                Toast.makeText(AddMahasiswaActivity.this, "Add Error: " + errorMsg, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showSuccessDialog(String nama, String nim) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Berhasil");
        builder.setMessage(nama + " NIM " + nim + " berhasil ditambahkan");
        builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                setResult(RESULT_OK);
                finish();
            }
        });
        builder.setCancelable(false);
        builder.show();
    }
}
