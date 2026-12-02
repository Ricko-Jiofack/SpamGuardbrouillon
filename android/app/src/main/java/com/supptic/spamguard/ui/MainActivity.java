package com.supptic.spamguard.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.supptic.spamguard.R;
import com.supptic.spamguard.model.MetriquesModele;
import com.supptic.spamguard.model.ReponseAnalyse;
import com.supptic.spamguard.viewmodel.SpamViewModel;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private SpamViewModel viewModel;
    private EditText etMessage;
    private Button btnAnalyser;
    private Button btnMetriques;
    private ProgressBar progressBar;
    private TextView tvResultat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        View rootView = findViewById(R.id.main);
        if (rootView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(rootView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        etMessage = findViewById(R.id.etMessage);
        btnAnalyser = findViewById(R.id.btnAnalyser);
        btnMetriques = findViewById(R.id.btnMetriques);
        progressBar = findViewById(R.id.progressBar);
        tvResultat = findViewById(R.id.tvResultat);

        viewModel = new ViewModelProvider(this).get(SpamViewModel.class);

        observerViewModel();

        btnAnalyser.setOnClickListener(v -> {
            String texte = etMessage.getText().toString();
            viewModel.analyserMessage(texte);
        });

        btnMetriques.setOnClickListener(v -> viewModel.chargerMetriques());
    }

    private void observerViewModel() {
        viewModel.getChargement().observe(this, enCours -> {
            if (enCours != null) {
                progressBar.setVisibility(enCours ? View.VISIBLE : View.GONE);
                btnAnalyser.setEnabled(!enCours);
                btnMetriques.setEnabled(!enCours);
            }
        });

        viewModel.getResultatAnalyse().observe(this, reponse -> {
            if (reponse != null) {
                double pourcentage = reponse.getProbabilite_spam() * 100.0;
                String resume = String.format(
                        Locale.getDefault(),
                        "Label : %s\nSpam : %s\nProbabilité spam : %.2f%%",
                        reponse.getLabel(),
                        reponse.isSpam() ? "Oui" : "Non",
                        pourcentage
                );
                tvResultat.setText(resume);
            }
        });

        viewModel.getMetriquesModele().observe(this, metriques -> {
            if (metriques != null) {
                String infos = String.format(
                        Locale.getDefault(),
                        "Modèle : %s\nExactitude : %.2f%%\nPrécision spam : %.2f%%\nRappel spam : %.2f%%\nF1 spam : %.2f%%",
                        metriques.getAlgorithme(),
                        metriques.getExactitude() * 100.0,
                        metriques.getPrecision_spam() * 100.0,
                        metriques.getRappel_spam() * 100.0,
                        metriques.getFl_spam() * 100.0
                );
                tvResultat.setText(infos);
            }
        });

        viewModel.getErreur().observe(this, messageErreur -> {
            if (messageErreur != null && !messageErreur.isEmpty()) {
                Toast.makeText(this, messageErreur, Toast.LENGTH_LONG).show();
                tvResultat.setText(messageErreur);
            }
        });
    }
}