package ec.edu.espe.countries.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;

public final class Country {
    private final String id;
    private final Object storedId;
    private final String name;
    private final String isoCode;
    private final long population;
    private final double areaSqKm;
    private final double grossDomesticProductUsd;
    private final double populationDensity;

    public Country(String name, String isoCode, long population, double areaSqKm, double gdpUsd) {
        name = name.strip();
        isoCode = isoCode.strip().toUpperCase(Locale.ROOT);
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Ingresa el nombre del país.");
        }
        if (!isoCode.matches("[A-Z]{3}")) {
            throw new IllegalArgumentException("El código ISO debe tener tres letras.");
        }
        if (population <= 0 || !Double.isFinite(areaSqKm) || areaSqKm <= 0) {
            throw new IllegalArgumentException("La población y el área deben ser mayores que cero.");
        }
        if (!Double.isFinite(gdpUsd) || gdpUsd < 0) {
            throw new IllegalArgumentException("El PIB debe ser un número mayor o igual a cero.");
        }
        this.id = null;
        this.storedId = null;
        this.name = name;
        this.isoCode = isoCode;
        this.population = population;
        this.areaSqKm = areaSqKm;
        this.grossDomesticProductUsd = gdpUsd;
        this.populationDensity = calculateDensity(population, areaSqKm);
    }

    Country(Object id, String name, String isoCode, long population, double areaSqKm,
            double gdpUsd, double density) {
        this.id = id == null ? null : id.toString();
        this.storedId = id;
        this.name = name;
        this.isoCode = isoCode;
        this.population = population;
        this.areaSqKm = areaSqKm;
        this.grossDomesticProductUsd = gdpUsd;
        this.populationDensity = density;
    }

    public static double calculateDensity(long population, double areaSqKm) {
        double result = population / areaSqKm;
        if (!Double.isFinite(result)) {
            throw new IllegalArgumentException("El área es demasiado pequeña para calcular la densidad.");
        }
        return round(result);
    }

    private static double round(double value) {
        return BigDecimal.valueOf(value).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    public double calculateGdpPerCapita() {
        return population > 0 ? round(grossDomesticProductUsd / population) : 0;
    }

    public String classifyDensity() {
        if (populationDensity >= 200) {
            return "Alta";
        }
        return populationDensity >= 50 ? "Media" : "Baja";
    }

    public Country withId(String newId) {
        return withStoredId(newId);
    }

    Country withStoredId(Object newId) {
        return new Country(newId, name, isoCode, population, areaSqKm,
                grossDomesticProductUsd, populationDensity);
    }

    public String getId() {
        return id;
    }

    Object getStoredId() {
        return storedId;
    }

    public String getName() {
        return name;
    }

    public String getIsoCode() {
        return isoCode;
    }

    public long getPopulation() {
        return population;
    }

    public double getAreaSqKm() {
        return areaSqKm;
    }

    public double getGrossDomesticProductUsd() {
        return grossDomesticProductUsd;
    }

    public double getPopulationDensity() {
        return populationDensity;
    }
}
