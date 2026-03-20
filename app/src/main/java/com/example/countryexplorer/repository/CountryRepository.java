package com.example.countryexplorer.repository;

import androidx.lifecycle.MutableLiveData;
import com.example.countryexplorer.model.Country;
import com.example.countryexplorer.network.RetrofitClient;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CountryRepository {

    private MutableLiveData<List<Country>> countriesLiveData = new MutableLiveData<>();
    private MutableLiveData<String> errorLiveData = new MutableLiveData<>();

    public MutableLiveData<List<Country>> getCountries() {
        return countriesLiveData;
    }

    public MutableLiveData<String> getError() {
        return errorLiveData;
    }

    public void fetchCountries() {
        RetrofitClient.getInstance().getApiService()
                .getAllCountries()
                .enqueue(new Callback<List<Country>>() {

                    @Override
                    public void onResponse(Call<List<Country>> call,
                                           Response<List<Country>> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            countriesLiveData.setValue(response.body());
                        } else {
                            errorLiveData.setValue("Failed to load countries");
                        }
                    }

                    @Override
                    public void onFailure(Call<List<Country>> call, Throwable t) {
                        t.printStackTrace();
                        errorLiveData.setValue("Network error: " + t.getMessage());
                    }
                });
    }
}