package com.khadijafleming.weatherviewer;

import org.json.JSONObject;

public class Weather {
    public String day;
    public String temperature;
    public String icon;

    public Weather(JSONObject forecast) {
        this.day = forecast.optString("dt_txt", "N/A");
        JSONObject main = forecast.optJSONObject("main");
        this.temperature = main != null ? main.optString("temp", "N/A") + "°C" : "N/A";
        this.icon = forecast.optJSONArray("weather")
                .optJSONObject(0)
                .optString("icon", "");
    }
}

