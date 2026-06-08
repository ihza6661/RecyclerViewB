package com.ihzahmahendra.recyclerviewb;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import cz.msebera.android.httpclient.Header;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView1;
    private SwipeRefreshLayout swipeRefreshLayout1;
    private MahasiswaAdapter adapter;
    private List<MahasiswaModel> mahasiswaList;
    private FloatingActionButton fabAdd;
    private SearchView searchView;

    private final ActivityResultLauncher<Intent> addActivityResultLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    if (result.getResultCode() == RESULT_OK) {
                        fetchData();
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.swipeRefreshLayout1), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        recyclerView1 = findViewById(R.id.recyclerView1);
        swipeRefreshLayout1 = findViewById(R.id.swipeRefreshLayout1);
        fabAdd = findViewById(R.id.fabAdd);
        searchView = findViewById(R.id.searchView);

        mahasiswaList = new ArrayList<>();
        adapter = new MahasiswaAdapter(mahasiswaList);
        recyclerView1.setLayoutManager(new LinearLayoutManager(this));
        recyclerView1.setAdapter(adapter);

        adapter.setOnDeleteClickListener(new MahasiswaAdapter.OnDeleteClickListener() {
            @Override
            public void onDeleteClick(MahasiswaModel mahasiswa) {
                showDeleteConfirmationDialog(mahasiswa);
            }
        });

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                adapter.filter(newText);
                return true;
            }
        });

        swipeRefreshLayout1.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                fetchData();
            }
        });

        fabAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddMahasiswaActivity.class);
                addActivityResultLauncher.launch(intent);
            }
        });

        fetchData();
    }

    private void showDeleteConfirmationDialog(MahasiswaModel mahasiswa) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Konfirmasi Hapus");
        builder.setMessage("Apakah Anda yakin ingin menghapus " + mahasiswa.getNama() + " (" + mahasiswa.getNim() + ")?");
        builder.setPositiveButton("Hapus", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                deleteData(mahasiswa.getNim());
            }
        });
        builder.setNegativeButton("Batal", null);
        builder.show();
    }

    private void deleteData(String nim) {
        swipeRefreshLayout1.setRefreshing(true);
        String url = "https://stmikpontianak.cloud/011100862/hapusMahasiswa.php?nim=" + nim;
        
        Log.d("DELETE_DATA", "Deleting NIM: " + nim + " via " + url);
        AsyncHttpClient client = new AsyncHttpClient();
        client.get(url, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                swipeRefreshLayout1.setRefreshing(false);
                String response = new String(responseBody);
                Log.d("DELETE_DATA", "Success: " + response);
                try {
                    JSONObject jsonObject = new JSONObject(response);
                    String status = jsonObject.getString("status");
                    String message = jsonObject.getString("message");
                    Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();
                    if (status.equals("ok")) {
                        fetchData();
                    }
                } catch (JSONException e) {
                    Log.e("DELETE_DATA", "JSON Error: " + e.getMessage());
                    Toast.makeText(MainActivity.this, "Response: " + response, Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                swipeRefreshLayout1.setRefreshing(false);
                String errorMsg = error.getMessage();
                if (responseBody != null) {
                    errorMsg += " | Response: " + new String(responseBody);
                }
                Log.e("DELETE_DATA", "Failure: " + statusCode + " | " + errorMsg);
                Toast.makeText(MainActivity.this, "Delete Error: " + errorMsg, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void fetchData() {
        swipeRefreshLayout1.setRefreshing(true);
        // Mencoba menggunakan http (tanpa s) jika https bermasalah di emulator
        String url = "https://stmikpontianak.cloud/011100862/tampilMahasiswa.php";
        
        Log.d("FETCH_DATA", "Fetching from: " + url);
        AsyncHttpClient client = new AsyncHttpClient();
        // Mengatur timeout lebih lama
        client.setConnectTimeout(10000); 
        client.setUserAgent("Mozilla/5.0");
        client.get(url, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, byte[] responseBody) {
                swipeRefreshLayout1.setRefreshing(false);
                String response = new String(responseBody);
                Log.d("FETCH_DATA", "Success: " + response);
                try {
                    JSONArray jsonArray = new JSONArray(response);
                    mahasiswaList.clear();
                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                        MahasiswaModel mahasiswa = new MahasiswaModel();
                        // Sesuaikan Key dengan JSON dari gambar (NIM, Nama, JenisKelamin, JP)
                        mahasiswa.setNim(jsonObject.getString("NIM"));
                        mahasiswa.setNama(jsonObject.getString("Nama"));
                        mahasiswa.setJenisKelamin(jsonObject.getString("JenisKelamin"));
                        mahasiswa.setJp(jsonObject.getString("JP"));
                        mahasiswaList.add(mahasiswa);
                    }
                    adapter.updateData(mahasiswaList);
                } catch (JSONException e) {
                    Log.e("FETCH_DATA", "JSON Error: " + e.getMessage());
                    Toast.makeText(MainActivity.this, "JSON Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, byte[] responseBody, Throwable error) {
                swipeRefreshLayout1.setRefreshing(false);
                String errorMsg = error.getMessage();
                if (responseBody != null) {
                    errorMsg += " | Response: " + new String(responseBody);
                }
                Log.e("FETCH_DATA", "Failure: " + statusCode + " | " + errorMsg);
                Toast.makeText(MainActivity.this, "Fetch Error: " + errorMsg, Toast.LENGTH_SHORT).show();
            }
        });
    }
}