package com.khadijafleming.weatherviewer;

import androidx.appcompat.app.AppCompatActivity;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ListView;

import com.google.android.material.snackbar.Snackbar;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private EditText editTextCity;
    private ListView listView;
    private WeatherArrayAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextCity = findViewById(R.id.editTextCity);
        listView = findViewById(R.id.listView);

        findViewById(R.id.fab).setOnClickListener(v -> {
            dismissKeyboard(v);
            String city = editTextCity.getText().toString();
            if (!city.isEmpty()) {
                new FetchWeatherTask().execute(city);
            } else {
                Snackbar.make(v, "Enter a city", Snackbar.LENGTH_SHORT).show();
            }
        });
    }

    private void dismissKeyboard(View v) {
        InputMethodManager imm = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
        if (imm != null) imm.hideSoftInputFromWindow(v.getWindowToken(), 0);
    }

    private class FetchWeatherTask extends AsyncTask<String, Void, ArrayList<Weather>> {
        @Override
        protected ArrayList<Weather> doInBackground(String... params) {
            ArrayList<Weather> forecasts = new ArrayList<>();
            try {
                String city = params[0];
                String apiKey = "fbf31eacd4327fdea72f73bcc9d668cd"; // your API key
                URL url = new URL("https://api.openweathermap.org/data/2.5/forecast?q="
                        + city + "&units=metric&appid=" + apiKey);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                InputStreamReader reader = new InputStreamReader(connection.getInputStream());

                StringBuilder builder = new StringBuilder();
                int ch;
                while ((ch = reader.read()) != -1) builder.append((char) ch);

                JSONObject json = new JSONObject(builder.toString());
                JSONArray list = json.getJSONArray("list");

                for (int i = 0; i < list.length(); i++) {
                    forecasts.add(new Weather(list.getJSONObject(i)));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return forecasts;
        }

        @Override
        protected void onPostExecute(ArrayList<Weather> result) {
            if (result.isEmpty()) {
                Snackbar.make(listView, "No data found", Snackbar.LENGTH_SHORT).show();
            } else {
                adapter = new WeatherArrayAdapter(MainActivity.this, result);
                listView.setAdapter(adapter);
            }
        }
    }
}

