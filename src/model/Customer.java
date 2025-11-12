package model;

import java.io.Serializable;
import javax.persistence.*;

@Entity
@Table(name = "TB_CUSTOMER")
public class Customer implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private int id;

    @Column(name = "name", length = 100, nullable = false)
    @SwingColumn(description = "Nome")
    private String name;

    @Column(name = "cpf", length = 14, nullable = false, unique = true)
    @SwingColumn(description = "CPF")
    private String cpf;

    @Column(name = "phone", length = 16, nullable = false)
    @SwingColumn(description = "Telefone")
    private String phone;

    //constructor
    public Customer() {
        this.setId(0);
        this.setName("");
        this.setCpf("");
        this.setPhone("");
    }

    public Customer(int id, String name, String cpf, String phone) {
        this.setId(id);
        this.setName(name);
        this.setCpf(cpf);
        this.setPhone(phone);
    }

    //getters setters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCpf() {
        return cpf;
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

    public void setCpf(String cpf) {
        this.cpf = cpf.trim().isEmpty() ? "000.000.000-00" : cpf.trim();
    }

    public void setPhone(String phone) {
        this.phone = phone.trim().isEmpty() ? "(00) 0 0000-0000" : phone.trim();

    }

    //
    @Override
    public int hashCode() {
        int hash = 3;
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
        final Customer other = (Customer) obj;
        return this.id == other.id;
    }

    //
    @Override
    public String toString() {
        return this.name;
    }

}
