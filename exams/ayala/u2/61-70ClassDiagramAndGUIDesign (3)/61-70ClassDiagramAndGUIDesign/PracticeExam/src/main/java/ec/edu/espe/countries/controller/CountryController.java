package ec.edu.espe.countries.controller;

import com.mongodb.ErrorCategory;
import com.mongodb.MongoException;
import ec.edu.espe.countries.model.Country;
import ec.edu.espe.countries.model.CountryDAO;
import ec.edu.espe.countries.view.CountryView;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;
import javax.swing.SwingWorker;

public final class CountryController {
    private final CountryDAO countryDAO;
    private final CountryView countryView;
    private List<Country> countries = List.of();
    private Country selectedCountry;

    public CountryController(CountryDAO countryDAO, CountryView countryView) {
        this.countryDAO = countryDAO;
        this.countryView = countryView;
        countryView.onCreate(event -> handleCreate());
        countryView.onUpdate(event -> handleUpdate());
        countryView.onDelete(event -> handleDelete());
        countryView.onFind(event -> handleFindById());
        countryView.onClear(event -> clearSelection());
        countryView.onRefresh(event -> loadAllCountries());
        countryView.onTableSelection(event -> {
            if (!event.getValueIsAdjusting()) {
                handleTableSelection();
            }
        });
    }

    public void initialize() {
        countryView.setVisible(true);
        loadAllCountries();
    }

    private void handleCreate() {
        save(null);
    }

    private void handleUpdate() {
        if (selectedCountry != null) {
            save(selectedCountry);
        }
    }

    private void handleFindById() {
        String id = countryView.idInput();
        if (id.isEmpty()) {
            countryView.showStatus("Ingresa el ID de MongoDB.");
            return;
        }
        run(() -> countryDAO.findById(id), result -> {
            result.ifPresent(this::selectCountry);
            countryView.showStatus(result.isPresent() ? "País encontrado." : "El ID no existe.");
        });
    }

    private void handleTableSelection() {
        int row = countryView.selectedRow();
        if (row >= 0) {
            selectCountry(countries.get(row));
        }
    }

    private void selectCountry(Country country) {
        selectedCountry = country;
        countryView.displayCountry(country);
    }

    private void clearSelection() {
        selectedCountry = null;
        countryView.clearForm();
    }

    private void loadAllCountries() {
        refresh("");
    }

    private void save(Country selected) {
        try {
            Country changes = new Country(countryView.nameInput(), countryView.isoInput(),
                    Long.parseLong(countryView.populationInput()), Double.parseDouble(countryView.areaInput()),
                    Double.parseDouble(countryView.gdpInput()));
            if (selected == null) {
                run(() -> {
                    countryDAO.create(changes);
                    return "País creado.";
                }, this::afterChange);
            } else {
                run(() -> {
                    countryDAO.update(changes.withId(selected.getId()));
                    return "País actualizado.";
                }, this::afterChange);
            }
        } catch (NumberFormatException exception) {
            countryView.showStatus("Ingresa una población entera y números para área y PIB. Usa punto decimal.");
        } catch (IllegalArgumentException exception) {
            countryView.showStatus(exception.getMessage());
        }
    }

    private void handleDelete() {
        Country selected = selectedCountry;
        if (selected == null) {
            return;
        }
        String input = countryView.promptDeletionThreshold();
        if (input == null) {
            return;
        }
        try {
            int threshold = Integer.parseInt(input.strip());
            if (threshold <= 0) {
                throw new NumberFormatException();
            }
            if (countryView.confirmDelete(selected.getName())) {
                run(() -> {
                    if (countryDAO.count() >= threshold) {
                        throw new IllegalArgumentException("Borrado bloqueado: el total alcanza el umbral.");
                    }
                    countryDAO.deleteById(selected.getId());
                    return "País eliminado.";
                }, this::afterChange);
            }
        } catch (NumberFormatException exception) {
            countryView.showStatus("Ingresa un umbral entero mayor que cero.");
        }
    }

    private void afterChange(String message) {
        clearSelection();
        refresh(message + " ");
    }

    private void refresh(String message) {
        run(countryDAO::findAll, rows -> {
            countryView.renderTable(rows);
            countries = rows;
            String label = countries.size() == 1 ? " país" : " países";
            countryView.showStatus(message + countries.size() + label + " en MongoDB.");
        }, message);
    }

    private <T> void run(Callable<T> operation, Consumer<T> onSuccess) {
        run(operation, onSuccess, "");
    }

    private <T> void run(Callable<T> operation, Consumer<T> onSuccess, String message) {
        countryView.setBusy(true);
        countryView.showStatus(message + "Consultando MongoDB…");
        new SwingWorker<T, Void>() {
            @Override
            protected T doInBackground() throws Exception {
                return operation.call();
            }

            @Override
            protected void done() {
                countryView.setBusy(false);
                try {
                    onSuccess.accept(get());
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                    countryView.showStatus(message + "Operación interrumpida.");
                } catch (ExecutionException exception) {
                    countryView.showStatus(message + errorMessage(exception.getCause()));
                }
            }
        }.execute();
    }

    private String errorMessage(Throwable cause) {
        if (cause instanceof IllegalArgumentException) {
            return cause.getMessage();
        }
        if (cause instanceof MongoException mongo
                && ErrorCategory.fromErrorCode(mongo.getCode()) == ErrorCategory.DUPLICATE_KEY) {
            return "El código ISO ya existe.";
        }
        return "Error al operar con MongoDB. Revisa la conexión y los permisos.";
    }
}
