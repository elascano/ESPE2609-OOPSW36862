package ec.edu.espe.codeforjava.controller;


/**
 * Comando opcional para preparar MongoDB antes de abrir la aplicación.
 *
 * <p>Desde NetBeans se puede ejecutar esta clase como "Run File" o desde
 * Maven con:</p>
 *
 * <pre>mvn compile exec:java -Dexec.mainClass=ec.edu.espe.codeforjava.controller.DatabaseSetup</pre>
 */
public final class DatabaseSetup {

    private DatabaseSetup() {
    }

    public static void main(String[] args) {
        try (AppContext context = AppContext.getInstance()) {
            context.initializeDatabase();
            System.out.println("MongoDB listo: indices creados y usuarios iniciales verificados.");
            System.out.println("Usuarios de prueba: admin/1234 (Manager) y friend/1234 (Friends).");
        }
    }
}
