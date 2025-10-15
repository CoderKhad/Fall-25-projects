package com.khadijafleming.weatherviewer;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.squareup.picasso.Picasso;
import java.util.List;

public class WeatherArrayAdapter extends ArrayAdapter<Weather> {
    private final LayoutInflater inflater;

    static class ViewHolder {
        ImageView icon;
        TextView day;
        TextView temp;
    }

    public WeatherArrayAdapter(Context context, List<Weather> forecasts) {
        super(context, -1, forecasts);
        inflater = LayoutInflater.from(context);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.list_item, parent, false);
            holder = new ViewHolder();
            holder.icon = convertView.findViewById(R.id.imageViewIcon);
            holder.day = convertView.findViewById(R.id.textViewDay);
            holder.temp = convertView.findViewById(R.id.textViewTemp);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Weather weather = getItem(position);
        holder.day.setText(weather.day);
        holder.temp.setText(weather.temperature);

        String url = "https://openweathermap.org/img/w/" + weather.icon + ".png";
        Picasso.get().load(url).into(holder.icon);

        return convertView;
    }
}
