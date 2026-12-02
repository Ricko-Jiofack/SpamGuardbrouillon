package com.supptic.spamguard.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.supptic.spamguard.data.SpamRepository;
import com.supptic.spamguard.model.MetriquesModele;
import com.supptic.spamguard.model.ReponseAnalyse;

public class SpamViewModel extends ViewModel {

    private final SpamRepository repository;
    private final MutableLiveData<Boolean> chargement = new MutableLiveData<>(false);
    private final MutableLiveData<String> erreur = new MutableLiveData<>();
    private final MutableLiveData<ReponseAnalyse> resultatAnalyse = new MutableLiveData<>();
    private final MutableLiveData<MetriquesModele> metriquesModele = new MutableLiveData<>();

    public SpamViewModel() {
        this.repository = new SpamRepository();
    }

    public LiveData<Boolean> getChargement() {
        return chargement;
    }

    public LiveData<String> getErreur() {
        return erreur;
    }

    public LiveData<ReponseAnalyse> getResultatAnalyse() {
        return resultatAnalyse;
    }

    public LiveData<MetriquesModele> getMetriquesModele() {
        return metriquesModele;
    }

    public void analyserMessage(String texte) {
        if (texte == null || texte.trim().isEmpty()) {
            erreur.setValue("Veuillez saisir un message à analyser.");
            return;
        }

        chargement.setValue(true);
        erreur.setValue(null);

        LiveData<ReponseAnalyse> source = repository.analyserTexte(texte.trim(), erreur);
        source.observeForever(new androidx.lifecycle.Observer<ReponseAnalyse>() {
            @Override
            public void onChanged(ReponseAnalyse reponse) {
                chargement.setValue(false);
                if (reponse != null) {
                    resultatAnalyse.setValue(reponse);
                }
                source.removeObserver(this);
            }
        });
    }

    public void chargerMetriques() {
        chargement.setValue(true);
        erreur.setValue(null);

        LiveData<MetriquesModele> source = repository.chargerMetriquesModele(erreur);
        source.observeForever(new androidx.lifecycle.Observer<MetriquesModele>() {
            @Override
            public void onChanged(MetriquesModele metriques) {
                chargement.setValue(false);
                if (metriques != null) {
                    metriquesModele.setValue(metriques);
                }
                source.removeObserver(this);
            }
        });
    }
}