package com.example.weterynarz;

import static com.example.weterynarz.R.id.ok;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {


    //ListView listView1=findViewById(R.id.listView1);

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

  //  listView1.setOnClickListener(new AdapterView.onItemClickListener(){
  //     public void onItemClick (AdapterView<?> myAdapter, View myView, int myItemInt, long myIng){
  //         elementWybrany=(String) listView1.getItemAtPosition(myItemInt);
  //      }
  //  });

}
    public void zatwierdz (View View)
    {
        Button button1=findViewById(R.id.ok);
        TextView wynik=findViewById(R.id.wynik);
        EditText imie=findViewById(R.id.imie);
        EditText godzina=findViewById(R.id.godzina);
        EditText powod=findViewById(R.id.powod);

        String imie1 = imie.getText().toString();
        String godzina1= godzina.getText().toString();
        String powod1 = powod.getText().toString();

        wynik.setText(imie1+", "+powod1+" ,"+godzina1);
    }

}