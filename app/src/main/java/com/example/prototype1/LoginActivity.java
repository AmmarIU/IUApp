    package com.example.prototype1;

    import androidx.appcompat.app.AppCompatActivity;
    import android.content.Intent;
    import android.os.Bundle;
    import android.view.View;
    import android.widget.Button;
    import android.widget.EditText;
    import android.view.HapticFeedbackConstants;
    import android.widget.Toast;
    import java.util.HashMap;

    //Firebase libs
    import com.google.firebase.database.DatabaseReference;
    import com.google.firebase.database.FirebaseDatabase;

    public class LoginActivity extends AppCompatActivity {

        EditText emailEditText;
        EditText editTextTextPassword2;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.login);

            emailEditText = findViewById(R.id.editEditText);
            editTextTextPassword2 = findViewById(R.id.editTextTextPassword2);
            Button loginButton = findViewById(R.id.button);

            loginButton.setOnClickListener(new View.OnClickListener() {

                @Override
                public void onClick(View v) {
                    v.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY);
                    String email = emailEditText.getText().toString();
                    String pass = editTextTextPassword2.getText().toString();

                    // DSA User list
                    HashMap<String, String> users = new HashMap<>();
                    users.put("ammar.g27470@iqra.edu.pk", "p");
                    users.put("hamza.g27762@iqra.edu.pk", "1234");

                    boolean loginSuccessful = false;

                      //Validation checks
                    if (email.trim().isEmpty()) {
                        Toast.makeText(LoginActivity.this, "Please enter your email & password", Toast.LENGTH_SHORT).show();
                        return;
                    } else if (!email.trim().endsWith("@iqra.edu.pk")) {
                        Toast.makeText(LoginActivity.this, "Enter your Student Email", Toast.LENGTH_SHORT).show();
                        return;
                    } else if (pass.trim().isEmpty()) {
                        Toast.makeText(LoginActivity.this, "Please enter your password", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    String displayName;
                    // Hashmap user login hardcoded
                    if (users.containsKey(email) && users.get(email).equals(pass)) {
                        loginSuccessful = true;

                        // Firebase update only if login is valid
                        FirebaseDatabase database = FirebaseDatabase.getInstance("https://iufirebase-878a6-default-rtdb.asia-southeast1.firebasedatabase.app/");
                        DatabaseReference usersRef = database.getReference("users");
    //                    DatabaseReference postRef = database.getReference("posts");
    //                    postRef.child("w").setValue("w");

                        String userId = email.split("@")[0];
                        if (userId.contains(".")) {
                        displayName = userId.split("\\.")[0];
                    } else {
                        displayName = userId;
                    }
                        DatabaseReference meRef = usersRef.child(displayName);

                        usersRef.child(displayName).setValue("online").addOnCompleteListener(task -> {
                            if (task.isSuccessful()) {
                                Toast.makeText(LoginActivity.this, "Logged in", Toast.LENGTH_SHORT).show();
                            } else {
                                Toast.makeText(LoginActivity.this, "Failed: " + task.getException(), Toast.LENGTH_SHORT).show();
                            }

                            meRef.onDisconnect().setValue("offline");
                        });
                    } else {
                        Toast.makeText(LoginActivity.this, "Invalid credentials", Toast.LENGTH_SHORT).show();
                    }


                    // Moving to MAIN
                    if (loginSuccessful) {
                        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                        intent.putExtra("email", email);
                        startActivity(intent);
                        finish();
                    }
                }
            });
        }
    }
