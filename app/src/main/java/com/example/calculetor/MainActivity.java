package com.example.calculetor;

import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {
    Button btn1,btn2,btn3,btnadd,btn5,btn6,btn7,btnsub,btn9,btn10,btn11,btnmul,btn0,btn13,btnmode,btndev,btnenter,btnclear;
    EditText ed1;
    Boolean Add,Sub,Dev,Mul,Mode;
    Float res1,res2;
    Float ans;
    void storePte(){
        res1=Float.parseFloat(ed1.getText()+"");
    }
    void SetFalse(){
        Add=Sub=Dev=Mul=Mode=false;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btn1=(Button) findViewById(R.id.btn1);
        btn2=(Button) findViewById(R.id.btn2);
        btn3=(Button) findViewById(R.id.btn3);
        btn5=(Button) findViewById(R.id.btn5);
        btn6=(Button) findViewById(R.id.btn6);
        btn7=(Button) findViewById(R.id.btn7);
        btn9=(Button) findViewById(R.id.btn9);
        btn10=(Button) findViewById(R.id.btn10);
        btn11=(Button) findViewById(R.id.btn11);
        btn0=(Button) findViewById(R.id.btn0);
        btn13=(Button) findViewById(R.id.btn13);
        btnadd=(Button) findViewById(R.id.btnadd);
        btnsub=(Button) findViewById(R.id.btnsub);
        btnmul=(Button) findViewById(R.id.btnmul);
        btnmode=(Button) findViewById(R.id.btnmode);
        btndev=(Button) findViewById(R.id.btndev);
        btnenter=(Button) findViewById(R.id.btnenter);
        btnclear=(Button) findViewById(R.id.btnclear);
        ed1=(EditText) findViewById(R.id.ed1);


        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ed1.setText(ed1.getText()+ "1");
            }
        });
        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ed1.setText(ed1.getText()+ "2");
            }
        });
        btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ed1.setText(ed1.getText()+ "3");
            }
        });


        btn5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ed1.setText(ed1.getText()+ "4");
            }
        });
        btn6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ed1.setText(ed1.getText()+ "5");
            }
        });

        btn7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ed1.setText(ed1.getText()+ "6");
            }
        });

        btn9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ed1.setText(ed1.getText()+ "7");
            }
        });
        btn10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ed1.setText(ed1.getText()+ "8");
            }
        });
        btn11.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ed1.setText(ed1.getText()+ "9");
            }
        });
        btn0.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ed1.setText(ed1.getText()+ "0");
            }
        });

        btn13.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ed1.setText(ed1.getText()+ ".");
            }
        });

//  computtison start


        btnadd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (ed1==null){
                    ed1.setText("");
                }
                else {
                    storePte();
                    SetFalse();
                    Add=true;
                    ed1.setText(null);
                }

            }
        });


        btnsub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (ed1==null){
                    ed1.setText("");
                }
                else {
                    storePte();
                    SetFalse();
                    Sub=true;
                    ed1.setText(null);
                }

            }
        });

        btnmul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (ed1==null){
                    ed1.setText("");
                }
                else {
                    storePte();
                    SetFalse();
                    Mul=true;
                    ed1.setText(null);
                }

            }
        });


        btndev.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (ed1==null){
                    ed1.setText("");
                }
                else {
                    storePte();
                    SetFalse();
                    Dev=true;
                    ed1.setText(null);
                }

            }
        });

        btnmode.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (ed1==null){
                    ed1.setText("");
                }
                else {
                    storePte();
                    SetFalse();
                    Mode=true;
                }

            }
        });



        btnenter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(Add){
                    ed1.setText(Float.parseFloat(ed1.getText()+"")+res1 + "");
                }


            }
        });








    }
}