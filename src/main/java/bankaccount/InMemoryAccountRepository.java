package bankaccount;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryAccountRepository<T extends BankAccount> implements CrudRepository<T,Long>{

    private final Map<Long, T> storage = new HashMap<>();
    private long nextId=1L;

    @Override
    public T create(T entity) {
        entity.setId(nextId);
        storage.put(entity.getId(),entity);
        return entity;
    }

    @Override
    public T findById(Long id) {
        return storage.get(id);
    }

    @Override
    public List<T> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public T update(T entity) {
        // Simple implementation: assume entity already exists
        storage.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public boolean deleteById(Long id) {
        return storage.remove(id) != null;
    }
}
