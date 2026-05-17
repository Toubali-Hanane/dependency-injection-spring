package net.toubali.metier;

import net.toubali.dao.IDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service("metier")
public class MetierImpl implements IMetier {

    private IDao dao; //couplage faible
    @Override
    public double calcul() {
        double t= dao.getData();
        double res=1000* Math.cos((t*2*Math.PI)/Math.random());
        return res;
    }
/* il permet d’injecter dans l'attribut  dao
 * un objet d’une classe qui implémente interface  IDao
 * au moment de l'instantiation
 */
    public MetierImpl(@Qualifier("d2") IDao dao) {
        this.dao = dao;
    }

   /* public MetierImpl() {
    }*/

    /* il permet d’injecter dans l'attribut dao
     * un objet d’une classe qui implémente interface  IDao
     * après instantiation
     */
    public void setDao(IDao dao) {
        this.dao = dao;
    }
}
