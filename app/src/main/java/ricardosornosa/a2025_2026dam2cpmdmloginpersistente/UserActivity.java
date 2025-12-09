package ricardosornosa.a2025_2026dam2cpmdmloginpersistente;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class UserActivity extends AppCompatActivity {

    private Button btnLogout;
    private TextView lblEmail;
    private TextView lblPassword;

    private SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user);

        inicializarVistas();
        sp = getSharedPreferences(Constantes.USUARIOS, MODE_PRIVATE);

        String email = sp.getString(Constantes.EMAIL, "");
        lblEmail.setText(email);

        String password = sp.getString(Constantes.PASSWORD, "");
        lblPassword.setText(Constantes.decodificar(password));

        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences.Editor editor = sp.edit();
                editor.clear();
                editor.apply();

                Intent intent = new Intent(
                        UserActivity.this,
                        MainActivity.class
                );
                startActivity(intent);
                finish();
            }
        });
    }

    private void inicializarVistas() {
        btnLogout = findViewById(R.id.btnLogoutUser);
        lblEmail = findViewById(R.id.lblEmailUser);
        lblPassword = findViewById(R.id.lblPasswordUser);
    }
}