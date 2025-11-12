package model;

import java.io.Serializable;
import javax.persistence.*;

@Entity
@Table(name = "TB_SUPPLIER")
public class Supplier implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    @SwingColumn(description = "Id")
    private int id;

    @Column(name = "name", length = 100, nullable = false)
    @SwingColumn(description = "Nome")
    private String name;

    @Column(name = "cnpj", length = 18, nullable = false, unique = true)
    @SwingColumn(description = "CNPJ")
    private String cnpj;

    @Column(name = "phone", length = 17, nullable = false)
    @SwingColumn(description = "Telefone")
    private String phone;

    //constructor
    public Supplier() {
        this.setId(0);
        this.setName("");
        this.setCnpj("");
        this.setPhone("");
    }

    public Supplier(int id, String name, String cnpj, String phone) {
        this.setId(id);
        this.setName(name);
        this.setCnpj(cnpj);
        this.setPhone(phone);
    }

    //getters setters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCnpj() {
        return cnpj;
    }

    public String getPhone() {
        return phone;
    }

    //
    public void setId(int id) {
        this.id = id < 0 ? 0 : id;
    }

    public void setName(String name) {
        this.name = name.trim().isEmpty() ? "SEM NOME" : name.trim().toUpperCase();
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj.trim().isEmpty() ? "00.000.000/0000-00" : cnpj.trim();
    }

    public void setPhone(String phone) {
        this.phone = phone.trim().isEmpty() ? "(00) 0 0000-0000" : phone.trim();
    }

    //
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 41 * hash + this.id;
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
        final Supplier other = (Supplier) obj;
        return this.id == other.id;
    }

    //
    @Override
    public String toString() {
        return this.name;
    }

}
