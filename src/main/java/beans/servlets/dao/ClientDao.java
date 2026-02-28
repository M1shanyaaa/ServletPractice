package beans.servlets.dao;

import beans.servlets.model.Client;

import java.util.Optional;

public interface ClientDao {
    void save(Client client);
    Optional<Client> findById(Long id);

}