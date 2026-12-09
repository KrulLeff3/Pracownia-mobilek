package zsk.edu.myapplication;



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

        if (!email.contains("@")) {
            textMessage.setText("Nieprawidłowy adres e-mail");
        } else if (!password.equals(passwordRepeat)) {
            textMessage.setText("Hasła się różnią");
        } else {
            textMessage.setText("Witaj " + email);
        }
    }
}
