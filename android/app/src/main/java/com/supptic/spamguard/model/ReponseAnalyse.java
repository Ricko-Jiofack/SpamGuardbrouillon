package com.supptic.spamguard.model;

public class ReponseAnalyse {
    private boolean spam;
    private String label;
    private double probabilite_spam;

    public boolean isSpam() {
        return spam;
    }

    public void setSpam(boolean spam) {
        this.spam = spam;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getProbabilite_spam() {
        return probabilite_spam;
    }

    public void setProbabilite_spam(double probabilite_spam) {
        this.probabilite_spam = probabilite_spam;
    }
}