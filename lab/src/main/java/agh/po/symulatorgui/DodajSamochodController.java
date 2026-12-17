package agh.po.symulatorgui;

import agh.po.symulator.Pozycja;
import agh.po.symulator.Samochod;
import agh.po.symulator.Silnik;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.Sprzeglo;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class DodajSamochodController {

    @FXML private TextField modelTextField;
    @FXML private TextField registrationTextField;
    @FXML private TextField maxSpeedTextField;
    @FXML private ComboBox<RodzajSilnika> engineComboBox;
    @FXML private ComboBox<Integer> gearsComboBox;
    @FXML private Button confirmButton;
    @FXML private Button cancelButton;

    private SamochodController mainController;

    @FXML
    public void initialize() {
        engineComboBox.getItems().addAll(RodzajSilnika.values());
        engineComboBox.getSelectionModel().selectFirst();

        gearsComboBox.getItems().addAll(5, 6, 7);
        gearsComboBox.getSelectionModel().select(Integer.valueOf(6));
    }

    public void setMainController(SamochodController mainController) {
        this.mainController = mainController;
    }

    @FXML
    private void onConfirmButton() {
        String model = modelTextField.getText().trim();
        String nrRejest = registrationTextField.getText().trim();
        String speedText = maxSpeedTextField.getText().trim();

        if (model.isEmpty()) {
            pokazBlad("Podaj model samochodu.");
            return;
        }
        if (nrRejest.isEmpty()) {
            pokazBlad("Podaj numer rejestracyjny.");
            return;
        }
        if (mainController.czyNrRejestIstnieje(nrRejest)) {
            pokazBlad("Samochód o numerze rejestracyjnym \"" + nrRejest + "\" już istnieje na liście.");
            return;
        }

        double predkoscMax;
        try {
            predkoscMax = Double.parseDouble(speedText);
            if (predkoscMax <= 0) {
                pokazBlad("Prędkość maksymalna musi być większa od 0.");
                return;
            }
        } catch (NumberFormatException e) {
            pokazBlad("Prędkość maksymalna musi być poprawną liczbą.");
            return;
        }

        Silnik silnik = engineComboBox.getValue().utworz();
        int iloscBiegow = gearsComboBox.getValue();
        Sprzeglo sprzeglo = new Sprzeglo("LuK", "Standard", "Sprzęgło", 12.0, 1400.0);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(
                "ZF", iloscBiegow + "-biegowa", "Skrzynia " + iloscBiegow + "-biegowa",
                60.0, 5500.0, iloscBiegow, sprzeglo
        );

        Samochod nowy = new Samochod(nrRejest, model, predkoscMax, silnik, skrzynia, new Pozycja(50.0, 50.0));
        mainController.dodajSamochod(nowy);

        zamknijOkno();
    }

    @FXML
    private void onCancelButton() {
        zamknijOkno();
    }

    private void zamknijOkno() {
        ((Stage) confirmButton.getScene().getWindow()).close();
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd danych");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }
}
