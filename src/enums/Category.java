package enums;

public enum Category {

    A("Analgésico"),
    T("Antibiótico"),
    V("Vitamina"),
    O("Outro");

    private final String description;

    Category(String description) {
        this.description = description;
    }

    public String getDescricao() {
        return description;
    }

    @Override
    public String toString() {
        return description;
    }
}
