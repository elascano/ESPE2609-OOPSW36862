package ec.edu.espe.countries.model;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.IndexOptions;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.bson.types.ObjectId;
import java.util.concurrent.TimeUnit;
import org.bson.Document;

import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Indexes.ascending;

public final class CountryDAO implements AutoCloseable {
    private final MongoClient mongoClient;
    private final MongoCollection<Document> collection;
    private boolean indexReady;

    public CountryDAO(String uri, String database) {
        MongoClientSettings settings = MongoClientSettings.builder()
                .applyConnectionString(new ConnectionString(uri))
                .applyToClusterSettings(cluster -> cluster.serverSelectionTimeout(8, TimeUnit.SECONDS))
                .build();
        mongoClient = MongoClients.create(settings);
        collection = mongoClient.getDatabase(database).getCollection("countries");
    }

    public Country create(Country country) {
        ensureUniqueIso();
        ObjectId id = new ObjectId();
        collection.insertOne(toDocument(country).append("_id", id));
        return country.withStoredId(id);
    }

    public Optional<Country> findById(String id) {
        Document found = ObjectId.isValid(id) ? collection.find(eq("_id", new ObjectId(id))).first() : null;
        if (found == null) {
            found = collection.find(eq("_id", id)).first();
        }
        return Optional.ofNullable(found).map(this::toCountry);
    }

    public List<Country> findAll() {
        List<Country> countries = new ArrayList<>();
        for (Document document : collection.find().sort(ascending("name"))) {
            countries.add(toCountry(document));
        }
        return countries;
    }

    public Country update(Country country) {
        ensureUniqueIso();
        Object id = findById(country.getId()).orElseThrow(
                () -> new IllegalArgumentException("El país ya no existe.")).getStoredId();
        if (collection.updateOne(eq("_id", id),
                new Document("$set", toDocument(country))).getMatchedCount() == 0) {
            throw new IllegalArgumentException("El país ya no existe.");
        }
        return country.withStoredId(id);
    }

    public void deleteById(String id) {
        Country country = findById(id)
                .orElseThrow(() -> new IllegalArgumentException("El país ya no existe."));
        if (collection.deleteOne(eq("_id", country.getStoredId())).getDeletedCount() == 0) {
            throw new IllegalArgumentException("El país ya no existe.");
        }
    }

    public long count() {
        return collection.countDocuments();
    }

    private Country toCountry(Document document) {
        long population = document.get("population", Number.class).longValue();
        double area = document.get("areaSqKm", Number.class).doubleValue();
        Number density = document.get("populationDensity", Number.class);
        return new Country(document.get("_id"), document.getString("name"),
                document.getString("isoCode"), population, area,
                document.get("grossDomesticProductUsd", Number.class).doubleValue(),
                density == null ? Country.calculateDensity(population, area) : density.doubleValue());
    }

    private synchronized void ensureUniqueIso() {
        if (!indexReady) {
            collection.createIndex(ascending("isoCode"), new IndexOptions().unique(true));
            indexReady = true;
        }
    }

    private Document toDocument(Country country) {
        return new Document("name", country.getName())
                .append("isoCode", country.getIsoCode())
                .append("population", country.getPopulation())
                .append("areaSqKm", country.getAreaSqKm())
                .append("grossDomesticProductUsd", country.getGrossDomesticProductUsd())
                .append("populationDensity", country.getPopulationDensity())
                .append("gdpPerCapita", country.calculateGdpPerCapita())
                .append("densityCategory", country.classifyDensity());
    }

    @Override
    public void close() {
        mongoClient.close();
    }
}
