package com.poly.exercice1;

public class Proxym extends Entreprise{
    public Proxym(String immatriculation, Salarie salarie) {
        super(salarie);
    }

    @Override
    public void travailleChez() {
        System.out.print("Proxym est mon entreprise " );
        super.getSalarie().monTravail();

    }
}
