package controller;

import data.Dao;
import data.Data;
import java.util.List;
import javax.persistence.Query;
import model.Medicine;

public class DaoMedicine extends Dao<Medicine> {

    public List<Medicine> read() {
        String JPQL = "select m from Medicine m order by m.name";
        Query query = Data.getEm().createQuery(JPQL);
        return query.getResultList();
    }

    public List<Medicine> readAvailableItems() {
        String JPQL = "select m from Medicine m where m.amount > 0";
        Query query = Data.getEm().createQuery(JPQL);
        return query.getResultList();
    }

    public Medicine readById(int id) {
        return super.read(Medicine.class, id);
    }

//    public List<Medicine> readByName(String filter) {
//        String JPQL = "select m from Medicine m where m.name like ?1 order by m.name";
//        Query query = Data.getEm().createQuery(JPQL);
//        query.setParameter(1, '%' + filter.toUpperCase() + '%');
//        return query.getResultList();
//    }
}
