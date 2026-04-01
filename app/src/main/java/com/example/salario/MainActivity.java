package com.example.salario;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    //Adicionando os atributos
    private Button btnCalcular;
    private EditText edtResultado;
    private RadioButton rdb40, rdb45, rdb50;
    private RadioGroup rdgPorcentagem;
    private TextView textView5;


    @SuppressLint({"WrongViewCast", "MissingInflatedId"})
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
    //Conectando xml ao java
        edtResultado = findViewById(R.id.edtResultado);
        btnCalcular = findViewById(R.id.btnCalcular);
        rdb40 = findViewById(R.id.rdb40);
        rdb45 = findViewById(R.id.rdb45);
        rdb50 = findViewById(R.id.rdb50);
        rdgPorcentagem = findViewById(R.id.rdgPorcentagem);
        textView5 = findViewById(R.id.textView5);
    }

    public void calcular(View view) {
        // Pega o texto do EditText
        String valorDigitado = edtResultado.getText().toString();

        // 1. VERIFICAÇÃO: Se o campo estiver vazio, exibe um erro e para a execução.
        if (valorDigitado.isEmpty()) {
            edtResultado.setError("Por favor, insira um salário");
            return; // Sai do método para não dar erro
        }

        // Se passou na verificação, converte o valor para double
        double valor = Double.parseDouble(valorDigitado);
        double resultado = 0;

        // 2. CÁLCULO: Mantém a mesma lógica, mas agora é mais seguro
        if (rdb40.isChecked()) {
            resultado = valor * 1.40;
        } else if (rdb45.isChecked()) {
            resultado = valor * 1.45;
        } else if (rdb50.isChecked()) {
            resultado = valor * 1.50;
        } else {
            // Boa prática: Avisar o usuário se nenhuma opção foi marcada
            textView5.setText("Por favor, selecione um percentual.");
            return;
        }

        // 3. EXIBIÇÃO: Formata o resultado para parecer dinheiro (2 casas decimais)
        String resultadoFormatado = "Novo Salário: R$ " + String.format("%.2f", resultado);
        edtResultado.setText(resultadoFormatado);

        // Opcional: Limpar o campo de entrada após o cálculo
        // edtResultado.setText("");
    }

}







