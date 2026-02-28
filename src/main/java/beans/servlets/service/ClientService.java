package beans.servlets.service;

import beans.servlets.model.Client;
import beans.servlets.dao.ClientDao;
import org.mindrot.jbcrypt.BCrypt;

public class ClientService {
    private final ClientDao clientDao;

    public ClientService(ClientDao clientDao) {
        this.clientDao = clientDao;
    }

    public void createNewClient(String login, String password) {
        String hashPassword = BCrypt.hashpw(password, BCrypt.gensalt());

        Client client = new Client();
        client.setLogin(login);
        client.setPasswordHash(hashPassword);

        clientDao.save(client);
        System.out.println("Клієнт створений з ID: " + client.getId());
    }
}