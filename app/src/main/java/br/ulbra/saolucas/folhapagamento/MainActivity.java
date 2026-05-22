package br.ulbra.saolucas.folhapagamento;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    EditText edtNome, edtSalario, edtFilhos;
    RadioButton rbFem, rbMasc;
    Button btnCalcular;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        edtNome = findViewById(R.id.edtNome);
        edtSalario = findViewById(R.id.edtSalario);
        edtFilhos = findViewById(R.id.edtFilhos);
        rbMasc = findViewById(R.id.rbMasc);
        rbFem = findViewById(R.id.rbFem);
        btnCalcular = findViewById(R.id.btnCalcular);
        btnCalcular.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {

                if (edtNome.getText().toString().isEmpty() ||
                        edtFilhos.getText().toString().isEmpty() ||
                        edtSalario.getText().toString().isEmpty())
                {
                    Toast.makeText(MainActivity.this, "Preencha todos os campos", Toast.LENGTH_LONG).show();
                }else{

                        String nome, tratamento, resultado;
                double salario, inss = 0, ir = 0, salarioFamilia = 0, salarioLiquido;
                int filhos;

                nome = edtNome.getText().toString();
                salario = Double.parseDouble(edtSalario.getText().toString());
                filhos = Integer.parseInt(edtFilhos.getText().toString());

                if (rbMasc.isChecked()){
                    tratamento = "Sr.";
                } else {
                    tratamento = "Sra.";
                }

                    if (salario <= 1212) {
                        inss = salario * 0.075;

                    } else if (salario <= 2427.35) {
                        inss = salario * 0.09;

                    } else if (salario <= 3641.03) {
                        inss = salario * 0.12;

                    } else {
                        inss = salario * 0.14;
                    }

                    if (salario <= 1903.98) {
                        ir = 0;

                    } else if (salario <= 2826.65) {
                        ir = salario * 0.075;

                    } else if (salario <= 3751.05) {
                        ir = salario * 0.15;

                    } else {
                        ir = salario * 0.225;
                    }

                    if (salario <= 1212.00) {
                        salarioFamilia = 56.47 * filhos;
                    }

                salarioLiquido = salario - (inss+ir) + salarioFamilia;

                    DecimalFormat df = new DecimalFormat("0.00");

                resultado = "Resultados:\n"+
                        tratamento + "" + nome + "\n" +
                        "Salário bruto: R$" + df.format(salario) + "\n" +
                        "INSS: R$" + df.format(inss) + "\n" +
                        "IR: R$" + df.format(ir) + "\n" +
                        "Salário família: R$" + df.format(salarioFamilia) + "\n" +
                        "Salário líquido: R$" + df.format(salarioLiquido);
                
                AlertDialog.Builder dialogo = new AlertDialog.Builder(MainActivity.this);
                dialogo.setTitle("Resultados");
                dialogo.setMessage(resultado);
                dialogo.setPositiveButton("OK", null);
                dialogo.show();

            }}
        });
    }
}
