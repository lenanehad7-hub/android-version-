package com.example.androidversions;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private VersionAdapter adapter;
    private List<AndroidVersion> versionList;
    private Button btnSort;
    private boolean sortByName = true;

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

        recyclerView = findViewById(R.id.recyclerViewVersions);
        btnSort = findViewById(R.id.btnSort);

        // Initialize 12 Android versions data
        versionList = new ArrayList<>();
        versionList.add(new AndroidVersion(R.drawable.donat, "Donut", "1.6"));
        versionList.add(new AndroidVersion(R.drawable.eclair, "Éclair", "2.0 – 2.1"));
        boolean froyo = versionList.add(new AndroidVersion(R.drawable.froyo, "Froyo", "2.2 – 2.2.3"));
        versionList.add(new AndroidVersion(R.drawable.gingerbread, "Gingerbread", "2.3 – 2.3.7"));
        versionList.add(new AndroidVersion(R.drawable.honey, "Honeycomb", "3.0 – 3.2.6"));
        boolean sandwich = versionList.add(new AndroidVersion(R.drawable.icecreem, "Ice Cream Sandwich", "4.0 – 4.0.4"));
        versionList.add(new AndroidVersion(R.drawable.jelly, "Jelly Bean", "4.1 – 4.3.1"));
        versionList.add(new AndroidVersion(R.drawable.kitkat, "KitKat", "4.4 – 4.4.4"));
        versionList.add(new AndroidVersion(R.drawable.lollipop, "Lollipop", "5.0 – 5.1.1"));
        versionList.add(new AndroidVersion(R.drawable.marshmellow, "Marshmallow", "6.0 – 6.0.1"));
        versionList.add(new AndroidVersion(R.drawable.nougat, "Nougat", "7.0 – 7.1.2"));
        versionList.add(new AndroidVersion(R.drawable.oreo, "Oreo", "8.0 – 8.1"));

        // Setup RecyclerView with vertical LinearLayoutManager
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);

        adapter = new VersionAdapter(versionList, version -> {
            String message = "You selected: " + version.getCodeName() + " (" + version.getVersion() + ")";
            Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();
            Snackbar.make(findViewById(R.id.main), message, Snackbar.LENGTH_SHORT).show();
        });

        recyclerView.setAdapter(adapter);

        // Sort button click listener
        btnSort.setOnClickListener(v -> {
            if (sortByName) {
                // Sort by name ascending
                Collections.sort(versionList, new Comparator<AndroidVersion>() {
                    @Override
                    public int compare(AndroidVersion o1, AndroidVersion o2) {
                        return o1.getCodeName().compareToIgnoreCase(o2.getCodeName());
                    }
                });
                btnSort.setText("ترتيب: تنازلياً حسب الإصدار");
            } else {
                // Sort descending by version
                Collections.sort(versionList, new Comparator<AndroidVersion>() {
                    @Override
                    public int compare(AndroidVersion o1, AndroidVersion o2) {
                        return extractVersionNumber(o2.getVersion()).compareTo(extractVersionNumber(o1.getVersion()));
                    }
                });
                btnSort.setText("ترتيب: حسب الاسم");
            }
            sortByName = !sortByName;
            adapter.notifyDataSetChanged();
        });
    }

    private Double extractVersionNumber(String versionStr) {
        try {
            String clean = versionStr.split(" ")[0].replaceAll("[^\\d.]", "");
            if (clean.isEmpty()) return 0.0;
            // Handle cases like "4.4" or "2.0"
            return Double.parseDouble(clean);
        } catch (Exception e) {
            return 0.0;
        }
    }
}
