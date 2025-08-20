public class UserManager {
    public void createUser(String name, String email, String password) {
        // ❌ Múltiples responsabilidades en una clase
        // ❌ Validaciones repetitivas y hardcodeadas
        // ❌ Logging a System.out (no es profesional)
        // ❌ Sin manejo de excepciones
        // ❌ Lógica de negocio mezclada con I/O
        
        // Validación de nombre
        if(name == null || name.isEmpty()) {
            System.out.println("Error: Nombre vacío"); // ❌ Hardcoded
            return; // ❌ Falla silenciosa
        }
        if(name.length() < 2) {
            System.out.println("Error: Nombre muy corto");
            return;
        }
        
        // Validación de email
        if(email == null || !email.contains("@")) {
            System.out.println("Error: Email inválido"); // ❌ Validación básica
            return;
        }
        if(!email.contains(".")) {
            System.out.println("Error: Email sin dominio");
            return;
        }
        
        // Validación de password
        if(password == null || password.length() < 8) {
            System.out.println("Error: Password débil"); // ❌ Criterios hardcodeados
            return;
        }
        if(!password.matches(".*[0-9].*")) {
            System.out.println("Error: Password sin números");
            return;
        }
        
        // ❌ Lógica de creación mezclada
        System.out.println("Usuario creado: " + name);
        
        // ❌ Responsabilidad de notificación aquí
        System.out.println("Email enviado a: " + email);
        
        // ❌ Logging primitivo
        System.out.println("Log: Usuario " + name + " creado en " + new Date());
        
        // ❌ Posible operación de base de datos aquí
        System.out.println("Usuario guardado en BD");
    }
}
analiza este código, contiene comentarios señalando errores 
