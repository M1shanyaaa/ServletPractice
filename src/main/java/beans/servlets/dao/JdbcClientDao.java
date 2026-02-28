package beans.servlets.dao;

import beans.servlets.model.Client;
import beans.servlets.util.DatabaseConnectionManager;

import java.sql.*;
import java.util.Optional;

public class JdbcClientDao implements ClientDao {
    private static final JdbcClientDao INSTANCE = new JdbcClientDao();

    String INSERT_INTO = "INSERT INTO clients (login, password_hash) VALUES (?, ?)";


    public JdbcClientDao() {
    }

    public static JdbcClientDao getInstance() {
        return INSTANCE;
    }

    @Override
    public void save(Client client) {

        try (Connection connection = DatabaseConnectionManager.getConnection();
             PreparedStatement pStatement = connection.prepareStatement(INSERT_INTO, Statement.RETURN_GENERATED_KEYS)) {
            pStatement.setString(1, client.getLogin());
            pStatement.setString(2, client.getPasswordHash());
            pStatement.executeUpdate();
            try (ResultSet generatedKeys = pStatement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    client.setId(generatedKeys.getLong(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Помилка при збереженні клієнта", e);
        }
    }

    @Override
    public Optional<Client> findById(Long id) {
        return Optional.empty();
    }
}
