package data;

abstract public class Dao<T> {

    public void create(T object) {
        if (object == null) {
            throw new IllegalArgumentException("Objeto inválido.");
        }

        Data.getEm().getTransaction().begin();
        Data.getEm().persist(object);
        Data.getEm().getTransaction().commit();
    }

    public void update(T object) {
        Data.getEm().getTransaction().begin();
        Data.getEm().merge(object);
        Data.getEm().getTransaction().commit();
    }

    public void delete(T object) {
        if (object == null) {
            throw new IllegalArgumentException("Objeto inválido.");
        }
        
        Data.getEm().getTransaction().begin();
        Data.getEm().remove(object);
        Data.getEm().getTransaction().commit();
    }

    public T read(Class<T> type, int id) {
        return (Data.getEm().find(type, id));
    }
}
