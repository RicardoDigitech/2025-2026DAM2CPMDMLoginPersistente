package ricardosornosa.a2025_2026dam2cpmdmloginpersistente;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText txtEmail;
    private EditText txtPassword;
    private Button btnLogin;

    private SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inicializarVistas();
        sp = getSharedPreferences(Constantes.USUARIOS, MODE_PRIVATE);

        if (sp.contains(Constantes.EMAIL) && sp.contains(Constantes.PASSWORD)) {
            Intent intent = new Intent(
                    MainActivity.this,
                    UserActivity.class
            );
            startActivity(intent);
            finish();
        }

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = txtEmail.getText().toString();
                String password = txtPassword.getText().toString();

                if (email.equalsIgnoreCase("correo@server.com")
                        &&
                        password.equals("123456")) {

                    SharedPreferences.Editor editor = sp.edit();
                    editor.putString(Constantes.EMAIL, email);
                    editor.putString(Constantes.PASSWORD,
                            Constantes.codificar(password));
                    editor.apply();

                    Intent intent = new Intent(
                            MainActivity.this,
                            UserActivity.class
                    );
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(MainActivity.this, "Datos incorrectos", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void inicializarVistas() {
        txtEmail = findViewById(R.id.txtEmailMain);
        txtPassword = findViewById(R.id.txtPasswordMain);
        btnLogin = findViewById(R.id.btnLoginMain);
    }
}