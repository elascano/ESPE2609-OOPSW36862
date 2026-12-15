package ec.edu.espe.util;

import ec.edu.espe.countries.controller.CountryController;
import ec.edu.espe.countries.model.CountryDAO;
import ec.edu.espe.countries.view.CountryView;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public final class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::start);
    }

    private static void start() {
        String uri = System.getenv("MONGODB_URI");
        if (uri == null || uri.isBlank()) {
            JOptionPane.showMessageDialog(null, "Configura la variable MONGODB_URI para iniciar.");
            return;
        }
        setNimbusLookAndFeel();
        try {
            String database = System.getenv().getOrDefault("MONGODB_DATABASE", "countries_db");
            CountryDAO connection = new CountryDAO(uri, database);
            CountryView view = new CountryView();
            view.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent event) {
                    connection.close();
                }
            });
            new CountryController(connection, view).initialize();
        } catch (IllegalArgumentException exception) {
            JOptionPane.showMessageDialog(null, "Revisa MONGODB_URI y MONGODB_DATABASE.");
        }
    }
    private static void setNimbusLookAndFeel() {
        try {
            for (UIManager.LookAndFeelInfo theme : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(theme.getName())) {
                    UIManager.setLookAndFeel(theme.getClassName());
                    return;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ignored) {
            // Swing usa su tema predeterminado si Nimbus no está disponible.
        }
    }
}
