package controller;

import data.Dao;
import data.Data;
import java.util.List;
import javax.persistence.Query;
import model.Customer;

public class DaoCustomer extends Dao<Customer> {

    public List<Customer> read() {
        String JPQL = "select c from Customer c order by c.name";
        Query query = Data.getEm().createQuery(JPQL);
        return query.getResultList();
    }

    public Customer readById(int id) {
        return super.read(Customer.class, id);
    }
}
