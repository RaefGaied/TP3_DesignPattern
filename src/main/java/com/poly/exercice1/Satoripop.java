package com.poly.exercice1;

public class Satoripop extends Entreprise{
    public Satoripop(String immatriculation, Salarie salarie) {
        super(salarie);
    }

    @Override
    public void travailleChez() {
        System.out.print("Satoripop est mon entreprise");
        super.salarie.monTravail();;

    }
}
