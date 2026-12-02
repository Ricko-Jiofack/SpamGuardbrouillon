package com.supptic.spamguard.data;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.supptic.spamguard.model.MetriquesModele;
import com.supptic.spamguard.model.ReponseAnalyse;
import com.supptic.spamguard.model.RequeteAnalyse;
import com.supptic.spamguard.network.ApiService;
import com.supptic.spamguard.network.RetrofitClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SpamRepository {

    private final ApiService apiService;

    public SpamRepository() {
        this.apiService = RetrofitClient.getApiService();
    }

    public LiveData<ReponseAnalyse> analyserTexte(String texte, MutableLiveData<String> erreurLiveData) {
        MutableLiveData<ReponseAnalyse> resultatLiveData = new MutableLiveData<>();
        RequeteAnalyse requete = new RequeteAnalyse(texte);

        apiService.analyserMessage(requete).enqueue(new Callback<ReponseAnalyse>() {
            @Override
            public void onResponse(Call<ReponseAnalyse> call, Response<ReponseAnalyse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    resultatLiveData.setValue(response.body());
                } else {
                    erreurLiveData.setValue("Erreur serveur : code " + response.code());
                }
            }

            @Override
            public void onFailure(Call<ReponseAnalyse> call, Throwable t) {
                erreurLiveData.setValue("Erreur réseau : " + t.getMessage());
            }
        });

        return resultatLiveData;
    }

    public LiveData<MetriquesModele> chargerMetriquesModele(MutableLiveData<String> erreurLiveData) {
        MutableLiveData<MetriquesModele> metriquesLiveData = new MutableLiveData<>();

        apiService.obtenirMetriquesModele().enqueue(new Callback<MetriquesModele>() {
            @Override
            public void onResponse(Call<MetriquesModele> call, Response<MetriquesModele> response) {
                if (response.isSuccessful() && response.body() != null) {
                    metriquesLiveData.setValue(response.body());
                } else {
                    erreurLiveData.setValue("Erreur métriques : code " + response.code());
                }
            }

            @Override
            public void onFailure(Call<MetriquesModele> call, Throwable t) {
                erreurLiveData.setValue("Erreur réseau : " + t.getMessage());
            }
        });

        return metriquesLiveData;
    }
}