package ec.edu.espe.codeforjava.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Pbkdf2PasswordEncryptorTest {

    private final Pbkdf2PasswordEncryptor encryptor = new Pbkdf2PasswordEncryptor();

    @Test
    void elHashNoContieneLaContrasenaEnTextoPlano() {
        String hash = encryptor.encrypt("1234");

        assertNotEquals("1234", hash);
        assertFalse(hash.contains("1234"));
        assertTrue(hash.startsWith("pbkdf2_sha256$"));
    }

    @Test
    void verificaLaContrasenaCorrecta() {
        String hash = encryptor.encrypt("ClaveSegura2026");

        assertTrue(encryptor.matches("ClaveSegura2026", hash));
    }

    @Test
    void rechazaLaContrasenaIncorrecta() {
        String hash = encryptor.encrypt("ClaveSegura2026");

        assertFalse(encryptor.matches("otraClave", hash));
    }

    @Test
    void usaUnaSalDistintaParaCadaHash() {
        String firstHash = encryptor.encrypt("1234");
        String secondHash = encryptor.encrypt("1234");

        assertNotEquals(firstHash, secondHash);
        assertTrue(encryptor.matches("1234", firstHash));
        assertTrue(encryptor.matches("1234", secondHash));
    }
}
