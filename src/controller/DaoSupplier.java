package controller;

import data.Dao;
import data.Data;
import java.util.List;
import javax.persistence.Query;
import model.Supplier;

public class DaoSupplier extends Dao<Supplier> {

    public List<Supplier> read() {
        String JPQL = "select s from Supplier s order by s.name";
        Query query = Data.getEm().createQuery(JPQL);
        return query.getResultList();
    }

    public Supplier readById(int id) {
        return super.read(Supplier.class, id);
    }

}
