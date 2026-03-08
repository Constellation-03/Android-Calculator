package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;

import androidx.core.view.WindowInsetsCompat;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.Scriptable;

public class MainActivity extends AppCompatActivity {
TextView input, output;
Button all, clear, Eq;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            input = findViewById(R.id.t1);
            output = findViewById(R.id.t2);
            all = findViewById(R.id.AC);
            clear = findViewById(R.id.Clear);
            Eq = findViewById(R.id.Equals);
            Eq.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String inp=input.getText().toString();
                    Context context=Context.enter();
                    context.setOptimizationLevel(-1);
                    Scriptable scriptable=context.initStandardObjects();
                    String result=context.evaluateString(scriptable,inp,"JavaScript",1,null).toString();
                    output.setText(result);
                }
            });
            all.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    input.setText("");
                    output.setText("");
                }
            });
            clear.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String text=input.getText().toString();
                    input.setText(text.substring(0,text.length()-1));
                }
            });
            return insets;
        });
    }
    public void getvalue(View view) {
        Button btn=(Button) view;
        input.setText(input.getText().toString()+btn.getText().toString());
    }
}
