package model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import javax.persistence.*;

@Entity
@Table(name = "TB_SALE")
public class Sale implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    @SwingColumn(description = "Id")
    private int id;

    @OneToOne(cascade = CascadeType.DETACH, fetch = FetchType.EAGER)
    @JoinColumn(name = "buyer_id", nullable = false, referencedColumnName = "id")
    @SwingColumn(description = "Comprador")
    private Customer buyer;

    @Column(name = "date", nullable = false)
    @SwingColumn(description = "Data")
    private LocalDate date;

    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.DETACH)
    @JoinColumn(name = "medicine_id", nullable = false, referencedColumnName = "id")
    @SwingColumn(description = "Item")
    private Medicine item;

    @SwingColumn(description = "Qtd")
    @Column(name = "amount", nullable = false)
    private int amount;

    @Column(name = "final_value", nullable = false, precision = 10, scale = 2)
    @SwingColumn(description = "Valor")
    private BigDecimal finalValue;

    //constructor
    public Sale() {
        this.setId(0);
        this.setBuyer(null);
        this.setFinalValue(BigDecimal.ZERO);
        this.setDate(LocalDate.now());
    }

    public Sale(int id, Customer buyer, BigDecimal finalValue, LocalDate date) {
        this.setId(id);
        this.setBuyer(buyer);
        this.setFinalValue(finalValue);
        this.setDate(date);
    }

    //getters e setters
    public int getId() {
        return id;
    }

    public Customer getBuyer() {
        return buyer;
    }

    public BigDecimal getFinalValue() {
        return finalValue;
    }

    public LocalDate getDate() {
        return date;
    }

    public Medicine getItem() {
        return item;
    }

    public int getAmount() {
        return amount;
    }

    //
    public void setId(int id) {
        this.id = id < 0 ? 0 : id;
    }

    public void setBuyer(Customer buyer) {
        this.buyer = buyer == null ? new Customer() : buyer;
    }

    public void setFinalValue(BigDecimal finalValue) {
        if (finalValue == null || finalValue.compareTo(BigDecimal.ZERO) < 0) {
            this.finalValue = BigDecimal.ZERO;
        } else {
            this.finalValue = finalValue;
        }
    }

    public void setDate(LocalDate date) {
        this.date = date == null ? LocalDate.now() : date;
    }

    public void setItem(Medicine item) {
        this.item = item;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    //
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 47 * hash + this.id;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Sale other = (Sale) obj;
        return this.id == other.id;
    }

    //
    @Override
    public String toString() {
        return "Sale{" + "id=" + this.id + ", buyer=" + this.buyer.getName() + '}';
    }

}
