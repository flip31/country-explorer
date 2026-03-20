package com.example.countryexplorer.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.countryexplorer.R;
import com.example.countryexplorer.viewmodel.CountryViewModel;

public class CountryListFragment extends Fragment {

    private CountryViewModel viewModel;
    private CountryAdapter adapter;
    private ProgressBar progressBar;
    private RecyclerView recyclerView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_country_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        progressBar = view.findViewById(R.id.progressBar);
        recyclerView = view.findViewById(R.id.recyclerView);

        // Set up RecyclerView with 2 columns
        adapter = new CountryAdapter();
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
        recyclerView.setAdapter(adapter);

        // Set up ViewModel
        viewModel = new ViewModelProvider(this).get(CountryViewModel.class);

        // Observe countries list
        viewModel.getCountries().observe(getViewLifecycleOwner(), countries -> {
            progressBar.setVisibility(View.GONE);
            adapter.setCountries(countries);
        });

        // Observe errors
        viewModel.getError().observe(getViewLifecycleOwner(), error -> {
            progressBar.setVisibility(View.GONE);
            Toast.makeText(getContext(), error, Toast.LENGTH_LONG).show();
        });

        // Start loading
        progressBar.setVisibility(View.VISIBLE);
        viewModel.loadCountries();
    }
}