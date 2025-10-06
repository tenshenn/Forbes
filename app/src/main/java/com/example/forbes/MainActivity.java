package com.example.forbes;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.forbes.adapter.BillionaireAdapter;
import com.example.forbes.model.Billionaire;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView listView = findViewById(R.id.listView);

        List<Billionaire> billionaires = new ArrayList<>();

        billionaires.add(new Billionaire("Elon Musk", "$245B", R.drawable.flag_united_states,
                "https://en.wikipedia.org/wiki/Elon_Musk"));
        billionaires.add(new Billionaire("Bernard Arnault & family", "$190B", R.drawable.flag_france,
                "https://en.wikipedia.org/wiki/Bernard_Arnault"));
        billionaires.add(new Billionaire("Mukesh Ambani", "$95B", R.drawable.flag_india,
                "https://en.wikipedia.org/wiki/Mukesh_Ambani"));
        billionaires.add(new Billionaire("Carlos Slim Helu & family", "$93B", R.drawable.flag_mexico,
                "https://en.wikipedia.org/wiki/Carlos_Slim"));
        billionaires.add(new Billionaire("Zhong Shanshan", "$62B", R.drawable.flag_china,
                "https://en.wikipedia.org/wiki/Zhong_Shanshan"));
        billionaires.add(new Billionaire("Amancio Ortega", "$90B", R.drawable.flag_spain,
                "https://en.wikipedia.org/wiki/Amancio_Ortega"));
        billionaires.add(new Billionaire("Francoise Bettencourt Meyers", "$74B", R.drawable.flag_france,
                "https://en.wikipedia.org/wiki/Fran%C3%A7oise_Bettencourt_Meyers"));
        billionaires.add(new Billionaire("Steve Ballmer", "$68B", R.drawable.flag_united_states,
                "https://en.wikipedia.org/wiki/Steve_Ballmer"));
        billionaires.add(new Billionaire("Gautam Adani", "$67B", R.drawable.flag_india,
                "https://en.wikipedia.org/wiki/Gautam_Adani"));
        billionaires.add(new Billionaire("Li Ka-shing", "$61B", R.drawable.flag_hong_kong,
                "https://en.wikipedia.org/wiki/Li_Ka-shing"));
        billionaires.add(new Billionaire("Wang Wei", "$60B", R.drawable.flag_china,
                "https://en.wikipedia.org/wiki/Wang_Wei_(businessman)"));
        billionaires.add(new Billionaire("Phil Knight", "$56B", R.drawable.flag_united_states,
                "https://en.wikipedia.org/wiki/Phil_Knight"));
        billionaires.add(new Billionaire("Michael Bloomberg", "$55B", R.drawable.flag_united_states,
                "https://en.wikipedia.org/wiki/Michael_Bloomberg"));
        billionaires.add(new Billionaire("Aliko Dangote", "$14B", R.drawable.flag_nigeria,
                "https://en.wikipedia.org/wiki/Aliko_Dangote"));
        billionaires.add(new Billionaire("Masayoshi Son", "$23B", R.drawable.flag_japan,
                "https://en.wikipedia.org/wiki/Masayoshi_Son"));


        BillionaireAdapter adapter = new BillionaireAdapter(this, billionaires);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Billionaire selected = billionaires.get(position);
            String url = selected.getBioUrl();

            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse(url));
            startActivity(intent);
        });
    }
}
