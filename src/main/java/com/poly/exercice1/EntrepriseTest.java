package com.poly.exercice1;

public class EntrepriseTest {

    public static void main(String[] args) {
        Salarie dev = new Developpeur();
        Salarie rh = new Specialiste_RH();
        Salarie cm = new Community_Manager();

        Entreprise vermeg = new Vermeg("DHRA85",dev);
        Entreprise proxym = new Proxym("AHJUA85",rh);
        Entreprise satoripop = new Satoripop("KIUO85",cm);

       vermeg.travailleChez();
       proxym.travailleChez();
       satoripop.travailleChez();

    }
}
