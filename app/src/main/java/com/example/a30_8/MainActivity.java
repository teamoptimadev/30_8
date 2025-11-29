package com.example.a30_8;



import androidx.appcompat.app.AppCompatActivity;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText editName, editAge, editDiagnosis;
    Button btnInsert, btnDisplay;
    ListView listPatients;

    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editName = findViewById(R.id.editName);
        editAge = findViewById(R.id.editAge);
        editDiagnosis = findViewById(R.id.editDiagnosis);

        btnInsert = findViewById(R.id.btnInsert);
        btnDisplay = findViewById(R.id.btnDisplay);

        listPatients = findViewById(R.id.listPatients);

        db = new DBHelper(this);

        btnInsert.setOnClickListener(v -> {
            db.insertPatient(
                    editName.getText().toString(),
                    editAge.getText().toString(),
                    editDiagnosis.getText().toString()
            );

            editName.setText("");
            editAge.setText("");
            editDiagnosis.setText("");
        });

        btnDisplay.setOnClickListener(v -> loadPatients());
    }

    private void loadPatients() {
        Cursor c = db.getAllPatients();
        ArrayList<String> list = new ArrayList<>();

        while (c.moveToNext()) {
            String name = c.getString(1);
            String age = c.getString(2);
            String diagnosis = c.getString(3);

            list.add(name + " | Age: " + age + " | " + diagnosis);
        }

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, list);

        listPatients.setAdapter(adapter);
    }
}
