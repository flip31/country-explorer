package com.example.countryexplorer.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.countryexplorer.R;
import com.example.countryexplorer.model.Country;
import java.util.ArrayList;
import java.util.List;

public class CountryAdapter extends RecyclerView.Adapter<CountryAdapter.CountryViewHolder> {

    private List<Country> countries = new ArrayList<>();

    public void setCountries(List<Country> countries) {
        this.countries = countries;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CountryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_country, parent, false);
        return new CountryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CountryViewHolder holder, int position) {
        Country country = countries.get(position);

        holder.tvCountryName.setText(country.getCommonName());
        holder.tvRegion.setText("Region: " + country.getRegion());
        holder.tvCapital.setText("Capital: " + country.getCapital());

        Glide.with(holder.itemView.getContext())
                .load(country.getFlagUrl())
                .into(holder.imgFlag);
    }

    @Override
    public int getItemCount() {
        return countries.size();
    }

    static class CountryViewHolder extends RecyclerView.ViewHolder {
        ImageView imgFlag;
        TextView tvCountryName, tvRegion, tvCapital;

        public CountryViewHolder(@NonNull View itemView) {
            super(itemView);
            imgFlag = itemView.findViewById(R.id.imgFlag);
            tvCountryName = itemView.findViewById(R.id.tvCountryName);
            tvRegion = itemView.findViewById(R.id.tvRegion);
            tvCapital = itemView.findViewById(R.id.tvCapital);
        }
    }
}