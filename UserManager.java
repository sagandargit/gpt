import java.time.LocalDateTime; // Uso de LocalDateTime para obtener la fecha y hora actual
import java.util.logging.Logger; // Logger de Java para un logging profesional

// Entidad User que utiliza el patrón Builder para su construcción
class User {
    private final String name;
    private final String email;
    private final String password;

    // Constructor privado que recibe los valores del Builder
    private User(Builder builder) {
        this.name = builder.name;
        this.email = builder.email;
        this.password = builder.password;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    // Builder interno para crear instancias inmutables de User
    public static class Builder {
        private String name;
        private String email;
        private String password;

        public Builder withName(String name) {
            this.name = name;
            return this;
        }

        public Builder withEmail(String email) {
            this.email = email;
            return this;
        }

        public Builder withPassword(String password) {
            this.password = password;
            return this;
        }

        // Construye la instancia final de User
        public User build() {
            return new User(this);
        }
    }
}

// Excepción personalizada para señalizar errores de validación de forma temprana
class ValidationException extends RuntimeException {
    public ValidationException(String message) {
        super(message);
    }
}

// Clase encargada exclusivamente de las validaciones de User
class UserValidator {
    private final int minNameLength;
    private final int minPasswordLength;

    // Reglas de validación configurables
    public UserValidator(int minNameLength, int minPasswordLength) {
        this.minNameLength = minNameLength;
        this.minPasswordLength = minPasswordLength;
    }

    // Método que aplica validaciones Fail Fast
    public void validate(User user) {
        if (user.getName() == null || user.getName().isBlank()) {
            throw new ValidationException("Nombre vacío");
        }
        if (user.getName().length() < minNameLength) {
            throw new ValidationException("Nombre muy corto");
        }
        if (user.getEmail() == null || !user.getEmail().contains("@")) {
            throw new ValidationException("Email inválido");
        }
        if (!user.getEmail().contains(".")) {
            throw new ValidationException("Email sin dominio");
        }
        if (user.getPassword() == null || user.getPassword().length() < minPasswordLength) {
            throw new ValidationException("Password débil");
        }
        if (!user.getPassword().matches(".*[0-9].*")) {
            throw new ValidationException("Password sin números");
        }
    }
}

// Servicio dedicado al envío de notificaciones
class NotificationService {
    private static final Logger logger = Logger.getLogger(NotificationService.class.getName());

    public void sendWelcomeEmail(User user) {
        // Simulación de envío de email con logging
        logger.info("Email enviado a: " + user.getEmail());
    }
}

// Servicio de negocio que coordina la creación de usuarios
class UserService {
    private static final Logger logger = Logger.getLogger(UserService.class.getName());
    private final UserValidator validator;
    private final NotificationService notificationService;

    public UserService(UserValidator validator, NotificationService notificationService) {
        this.validator = validator;
        this.notificationService = notificationService;
    }

    // Orquesta la creación del usuario delegando validación y notificación
    public void createUser(String name, String email, String password) {
        User user = new User.Builder()
                .withName(name)
                .withEmail(email)
                .withPassword(password)
                .build();

        validator.validate(user); // Fail Fast: detiene el flujo ante errores

        logger.info("Usuario " + user.getName() + " creado en " + LocalDateTime.now());
        notificationService.sendWelcomeEmail(user);
    }
}

// Punto de entrada que configura las dependencias y crea un usuario de ejemplo
public class UserManager {
    public static void main(String[] args) {
        UserValidator validator = new UserValidator(3, 8);
        NotificationService notificationService = new NotificationService();
        UserService userService = new UserService(validator, notificationService);

        userService.createUser("Alice", "alice@example.com", "pass1234");
