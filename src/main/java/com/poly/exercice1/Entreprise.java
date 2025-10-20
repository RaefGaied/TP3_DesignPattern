package com.poly.exercice1;


public abstract class Entreprise {
    protected String immatriculation;
    protected Salarie salarie;

    public Entreprise(Salarie salarie) {
        this.salarie = salarie;
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public void setImmatriculation(String immatriculation) {
        this.immatriculation = immatriculation;
    }

    public Salarie getSalarie() {
        return salarie;
    }

    public void setSalarie(Salarie salarie) {
        this.salarie = salarie;
    }

    public abstract void travailleChez();
}

