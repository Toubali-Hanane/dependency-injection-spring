package net.toubali.pres;

import net.toubali.dao.DaoImpl;
import net.toubali.metier.MetierImpl;

public class Pres1 {
    public static void main(String[] args) {

        DaoImpl d = new DaoImpl();
        MetierImpl metier=new MetierImpl(d);
       // metier.setDao(d);// injection des dépendances via le setter
        System.out.println("RES="+metier.calcul());

    }
}
