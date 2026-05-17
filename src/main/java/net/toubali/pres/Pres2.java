package net.toubali.pres;

import net.toubali.dao.IDao;
import net.toubali.metier.IMetier;

import java.io.File;
import java.util.Scanner;

public class Pres2 {
    public static void main(String[] args) throws Exception{

        Scanner scanner = new Scanner(new File("config.txt"));
       // DaoImpl d = new DaoImpl();

        String daoClassName=scanner.nextLine();
        Class cDao= Class.forName(daoClassName);
        IDao d=(IDao) cDao.newInstance();

        String metierClassName = scanner.nextLine();
        Class cMetier= Class.forName(metierClassName);
        IMetier metier =(IMetier) cMetier.getConstructor(IDao.class).newInstance(d);

        System.out.println("RES="+metier.calcul());



    }
}
