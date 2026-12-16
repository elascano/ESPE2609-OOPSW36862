/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.espe.contactbook;

import ec.edu.espe.contactbook.view.FrmContacts;
import java.awt.EventQueue;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

/**
 * Application entry point for the Contacts Book.
 *
 * @author Josselyn Ulcuango, CodeLex, @ESPE
 */
public class ContactBook {

    private static final Logger logger = Logger.getLogger(ContactBook.class.getName());

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ReflectiveOperationException | UnsupportedLookAndFeelException ex) {
            logger.log(Level.WARNING, "Could not apply system Look and Feel", ex);
        }

        EventQueue.invokeLater(() -> new FrmContacts().setVisible(true));
    }
}
