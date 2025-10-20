package com.poly.exercice1;

public class Vermeg extends Entreprise {

    public Vermeg(String immatriculation, Salarie salarie) {
        super(salarie);
    }

    @Override
    public void travailleChez() {
        System.out.print("Vermeg est mon entreprise " );
        super.getSalarie().monTravail();

    }
}
