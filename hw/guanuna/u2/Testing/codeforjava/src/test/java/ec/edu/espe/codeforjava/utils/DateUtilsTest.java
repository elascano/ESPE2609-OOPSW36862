package ec.edu.espe.codeforjava.utils;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DateUtilsTest {

    @Test
    void parseaFormatoDiaMesAnio() {
        assertTrue(DateUtils.parseBirthDate("15/05/2004").isPresent());
        assertEquals(LocalDate.of(2004, 5, 15), DateUtils.parseBirthDate("15/05/2004").orElseThrow());
    }

    @Test
    void parseaFormatoIso() {
        assertEquals(LocalDate.of(2004, 5, 15), DateUtils.parseBirthDate("2004-05-15").orElseThrow());
    }

    @Test
    void rechazaTextoQueNoEsFecha() {
        assertTrue(DateUtils.parseBirthDate("no es fecha").isEmpty());
    }

    @Test
    void convierteYFormateaSinPerderElDia() {
        LocalDate date = LocalDate.of(2004, 5, 15);
        Date javaDate = DateUtils.toDate(date);

        assertEquals("15/05/2004", DateUtils.format(javaDate));
    }
}
