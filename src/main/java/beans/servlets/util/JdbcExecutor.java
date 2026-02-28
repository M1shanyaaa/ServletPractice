package beans.servlets.util;

import beans.servlets.dao.ClientDao;
import beans.servlets.dao.JdbcClientDao;
import beans.servlets.service.ClientService;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

/**
 * Клас-слухач (listener) життєвого циклу веб-додатка.
 * Запускається сервером (Tomcat) автоматично при старті та зупинці застосунку.
 * <p>
 * Відповідає за ініціалізацію глобальних об'єктів (DAO та Service)
 * і збереження їх у {@link jakarta.servlet.ServletContext} для подальшого
 * використання сервлетами. Це реалізує патерн Application Context Scoped Singleton.
 * </p>
 * <p>
 * <b>Альтернативний підхід:</b><br>
 * Замість створення цього Listener-класу, налаштування та створення DAO/Service
 * можна виконувати всередині методу {@code init()} кожного окремого сервлета
 * (наприклад, у RegisterServlet). <br>
 * Однак підхід із Listener є кращим для масштабування, оскільки об'єкти
 * створюються лише один раз на весь додаток, а не для кожного сервлета окремо.
 * </p>
 */
@WebListener
public class JdbcExecutor implements ServletContextListener {

    /**
     * Метод викликається контейнером сервлетів під час запуску веб-додатка
     * (до того, як він почне приймати запити від клієнтів).
     *
     * @param sce об'єкт події, що містить посилання на ServletContext.
     */
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ClientDao clientDao = new JdbcClientDao();

        ClientService clientService = new ClientService(clientDao);

        sce.getServletContext().setAttribute("clientService", clientService);

        System.out.println("Application context та Синглтони успішно ініціалізовані.");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        // Тут тепер нічого закривати не треба, бо з'єднання закриваються самі в DAO (try-with-resources)
        System.out.println("Додаток зупиняється.");
    }
}