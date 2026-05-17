package net.toubali.dao;

import org.springframework.stereotype.Component;

@Component("d2")
public class DaoImplWS implements IDao{
    @Override
    public double getData() {
        System.out.println("Version Web Service");
        double t=32;
        return t;
    }
}
