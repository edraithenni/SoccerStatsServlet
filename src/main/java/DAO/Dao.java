package DAO;

import java.util.List;
import java.util.Optional;

public interface Dao<T> {

    Optional<T> get(int id);

    default Optional<T> get(int id1, int id2) {
        throw new UnsupportedOperationException("Composite key not supported");
    }

    List<T> getAll();

    void save(T t);

    void update(T t);

    void delete(T t);
}
