package zsk.edu.myapplication;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editEmail;
    private EditText editPassword;
    private EditText editPasswordRepeat;
    private TextView textMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editEmail = findViewById(R.id.editEmail);
        editPassword = findViewById(R.id.editPassword);
        editPasswordRepeat = findViewById(R.id.editPasswordRepeat);
        textMessage = findViewById(R.id.textMessage);
        Button buttonConfirm = findViewById(R.id.buttonConfirm);

        buttonConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                validateRegistration();
            }
        });
    }

    private void validateRegistration() {
        String email = editEmail.getText().toString();
        String password = editPassword.getText().toString();
        String passwordRepeat = editPasswordRepeat.getText().toString();

        textMessage.setTextColor(Color.RED);

        if (!email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            textMessage.setText("Nieprawidłowy adres e-mail");
        } else if (password.length() < 8) {
            textMessage.setText("Hasło musi mieć minimum 8 znaków");
        } else if (!password.matches(".*[0-9].*")) {
            textMessage.setText("Hasło musi zawierać minimum jedną cyfrę");
        } else if (!password.matches(".*[A-Z].*")) {
            textMessage.setText("Hasło musi zawierać minimum jedną wielką literę");
        } else if (!password.matches(".*[a-z].*")) {
            textMessage.setText("Hasło musi zawierać minimum jedną małą literę");
        } else if (!password.equals(passwordRepeat)) {
            textMessage.setText("Hasła się różnią");
        } else {
            textMessage.setText("");
            Intent intent = new Intent(MainActivity.this, WelcomeActivity.class);
            intent.putExtra("email", email);
            startActivity(intent);
        }
    }
}
