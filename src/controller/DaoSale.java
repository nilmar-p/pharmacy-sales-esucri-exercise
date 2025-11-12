package controller;

import data.Dao;
import data.Data;
import java.util.List;
import javax.persistence.Query;
import javax.swing.JOptionPane;
import model.Medicine;
import model.Sale;
import service.SaleService;

public class DaoSale extends Dao<Sale> {

    private final DaoMedicine daoMedicine = new DaoMedicine();

    public List<Sale> read() {
        String JPQL = "select s from Sale s order by s.date";
        Query query = Data.getEm().createQuery(JPQL);
        return query.getResultList();
    }

    public void create(Sale sale) {
        Medicine updatedMedicine = SaleService.updateMedicineFromSale(sale);

        if (updatedMedicine == null) {
            JOptionPane.showMessageDialog(null, "Erro de estoque insuficiente!", "Erro!", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Data.getEm().getTransaction().begin();
        Data.getEm().persist(sale);
        Data.getEm().getTransaction().commit();

        daoMedicine.update(updatedMedicine);
    }
}
