package com.ap1.pami.bimiv.sousa7tz;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText nota1, nota2, nota3, nota4, faltas;
    Button calcular;
    TextView resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        nota1 = findViewById(R.id.etNota1);
        nota2 = findViewById(R.id.etNota2);
        nota3 = findViewById(R.id.etNota3);
        nota4 = findViewById(R.id.etNota4);
        faltas = findViewById(R.id.etFaltas);
        calcular = findViewById(R.id.btnCalcular);
        resultado = findViewById(R.id.tvResultado);

        calcular.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){
                boolean retorno = validarCampos();

                if(retorno){
                    double n1 = Double.parseDouble(nota1.getText().toString());
                    double n2 = Double.parseDouble(nota2.getText().toString());
                    double n3 = Double.parseDouble(nota3.getText().toString());
                    double n4 = Double.parseDouble(nota4.getText().toString());
                    int nFaltas = Integer.parseInt(faltas.getText().toString());

                    double media = (n1 + n2 + n3 + n4) / 4.0;

                    if(media >= 6 && nFaltas <= 20) {
                        resultado.setText("Aluno foi aprovado com a média final: " + media);
                        resultado.setTextColor(getColor(R.color.green));
                    } else if(nFaltas > 20){
                        resultado.setText("Aluno foi REPROVADO por faltas.");
                        resultado.setTextColor(getColor(R.color.red));
                    } else {
                        resultado.setText("Aluno foi REPROVADO por nota.");
                        resultado.setTextColor(getColor(R.color.red));
                    }
                } else {
                    Toast.makeText(MainActivity.this, "PREENCHA TODOS OS CAMPOS", Toast.LENGTH_SHORT).show();
                }
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    private boolean validarCampos(){
        boolean camposValidados = true;

        if (nota1.getText().toString().isEmpty()){
            camposValidados = false;
            nota1.setError("Preencha o campo nota 1.");
        }
        if (nota2.getText().toString().isEmpty()){
            camposValidados = false;
            nota2.setError("Preencha o campo nota 2.");
        }
        if (nota3.getText().toString().isEmpty()){
            camposValidados = false;
            nota3.setError("Preencha o campo nota 3.");
        }
        if (nota4.getText().toString().isEmpty()){
            camposValidados = false;
            nota4.setError("Preencha o campo nota 4.");
        }
        if (faltas.getText().toString().isEmpty()){
            camposValidados = false;
            faltas.setError("Preencha o campo faltas.");
        }
        return camposValidados;
    }
}