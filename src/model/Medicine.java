package model;

import enums.Category;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

import javax.persistence.*;

@Entity
@Table(name = "TB_MEDICINE")
public class Medicine implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    @SwingColumn(description = "Id")
    private int id;

    @Column(name = "name", length = 100, nullable = false)
    @SwingColumn(description = "Medicamento")
    private String name;

    @Column(name = "category", length = 1, nullable = false)
    @Enumerated(EnumType.STRING)
    @SwingColumn(description = "Categoria")
    private Category category;

    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    @SwingColumn(description = "Preço")
    private BigDecimal price;

    @Column(name = "expirationDate", nullable = false)
    @SwingColumn(description = "Vencimento")
    private LocalDate expirationDate;

    @Column(name = "amount", nullable = false)
    @SwingColumn(description = "Qtd")
    private int amount;

    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.DETACH)
    @JoinColumn(name = "id_supplier", nullable = false, referencedColumnName = "id")
    @SwingColumn(description = "Fornecedor")
    private Supplier supplier;

    //construct
    public Medicine() {
        this.setId(0);
        this.setName("SEM NOME");
        this.setCategory(Category.O);
        this.setExpirationDate(LocalDate.now());
        this.setAmount(0);
        this.setSupplier(null);
    }

    public Medicine(int id, String name, Category category, BigDecimal price, LocalDate expirationDate, int amount, int idSupplier) {
        this.setId(id);
        this.setName(name);
        this.setCategory(category);
        this.setPrice(price);
        this.setExpirationDate(expirationDate);
        this.setAmount(amount);
        this.setSupplier(supplier);
    }

    //getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Category getCategory() {
        return category;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public LocalDate getExpirationDate() {
        return expirationDate;
    }

    public int getAmount() {
        return amount;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    //setter
    public void setId(int id) {
        this.id = id < 0 ? 0 : id;
    }

    public void setName(String name) {
        this.name = name.trim().isEmpty() ? "SEM NOME" : name.trim().toUpperCase();
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public void setPrice(BigDecimal price) {
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            this.price = BigDecimal.ZERO;
        } else {
            this.price = price;
        }
    }

    public void setExpirationDate(LocalDate expirationDate) {
        this.expirationDate = expirationDate == null ? LocalDate.now() : expirationDate;
    }

    public void setAmount(int amount) {
        this.amount = amount < 0 ? 0 : amount;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    //
    @Override
    public int hashCode() {
        int hash = 3;
        hash = 37 * hash + this.id;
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
        final Medicine other = (Medicine) obj;
        return this.id == other.id;
    }

    //
    @Override
    public String toString() {
        return this.name;
    }

}
