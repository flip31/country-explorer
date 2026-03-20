package com.example.countryexplorer.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.countryexplorer.model.Country;
import com.example.countryexplorer.repository.CountryRepository;
import java.util.List;

public class CountryViewModel extends ViewModel {

    private CountryRepository repository;
    private MutableLiveData<List<Country>> countriesLiveData;
    private MutableLiveData<String> errorLiveData;

    public CountryViewModel() {
        repository = new CountryRepository();
        countriesLiveData = repository.getCountries();
        errorLiveData = repository.getError();
    }

    public MutableLiveData<List<Country>> getCountries() {
        return countriesLiveData;
    }

    public MutableLiveData<String> getError() {
        return errorLiveData;
    }

    public void loadCountries() {
        repository.fetchCountries();
    }
}
