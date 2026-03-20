package com.example.countryexplorer.network;

import com.example.countryexplorer.model.Country;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface CountryApiService {

    @GET("all?fields=name,flags,capital,region,population")
    Call<List<Country>> getAllCountries();
}