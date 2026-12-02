package com.supptic.spamguard.model;

public class MetriquesModele {
    private String algorithme;
    private double exactitude;
    private double precision_spam;
    private double rappel_spam;
    private double fl_spam;

    public String getAlgorithme() {
        return algorithme;
    }

    public void setAlgorithme(String algorithme) {
        this.algorithme = algorithme;
    }

    public double getExactitude() {
        return exactitude;
    }

    public void setExactitude(double exactitude) {
        this.exactitude = exactitude;
    }

    public double getPrecision_spam() {
        return precision_spam;
    }

    public void setPrecision_spam(double precision_spam) {
        this.precision_spam = precision_spam;
    }

    public double getRappel_spam() {
        return rappel_spam;
    }

    public void setRappel_spam(double rappel_spam) {
        this.rappel_spam = rappel_spam;
    }

    public double getFl_spam() {
        return fl_spam;
    }

    public void setFl_spam(double fl_spam) {
        this.fl_spam = fl_spam;
    }
}