package com.supptic.spamguard.model;

public class RequeteAnalyse {
    private String texte;

    public RequeteAnalyse() {
    }

    public RequeteAnalyse(String texte) {
        this.texte = texte;
    }

    public String getTexte() {
        return texte;
    }

    public void setTexte(String texte) {
        this.texte = texte;
    }
}