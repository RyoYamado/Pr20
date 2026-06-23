package com.example.pr20;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private EditText edName, edSName, edMail, edPhone, edCity, edAge;
    private Button btnSave, btnRead;
    private TextView tvResult;
    private DatabaseReference myDataBase;
    private final String USER_KEY = "User";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edName = findViewById(R.id.edName);
        edSName = findViewById(R.id.edSName);
        edMail = findViewById(R.id.edMail);
        edPhone = findViewById(R.id.edPhone);
        edCity = findViewById(R.id.edCity);
        edAge = findViewById(R.id.edAge);
        btnSave = findViewById(R.id.btnSave);
        btnRead = findViewById(R.id.btnRead);
        tvResult = findViewById(R.id.tvResult);

        myDataBase = FirebaseDatabase.getInstance().getReference(USER_KEY);

        btnSave.setOnClickListener(this);
        btnRead.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btnSave) {
            saveUser();
        } else if (v.getId() == R.id.btnRead) {
            readUsers();
        }
    }

    private void saveUser() {
        User newUser = new User(
                edName.getText().toString(),
                edSName.getText().toString(),
                edMail.getText().toString(),
                edPhone.getText().toString(),
                edCity.getText().toString(),
                edAge.getText().toString());
        myDataBase.push().setValue(newUser);
        edName.setText("");
        edSName.setText("");
        edMail.setText("");
        edPhone.setText("");
        edCity.setText("");
        edAge.setText("");
    }

    private void readUsers() {
        myDataBase.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                StringBuilder builder = new StringBuilder();
                for (DataSnapshot child : snapshot.getChildren()) {
                    User user = child.getValue(User.class);
                    if (user != null) {
                        builder.append(user.name).append(" ")
                                .append(user.surname).append(", ")
                                .append(user.email).append(", ")
                                .append(user.phone).append(", ")
                                .append(user.city).append(", ")
                                .append(user.age).append("\n");
                    }
                }
                tvResult.setText(builder.toString());
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
            }
        });
    }
}
