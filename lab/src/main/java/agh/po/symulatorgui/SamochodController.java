package agh.po.symulatorgui;

import agh.po.symulator.Komponent;
import agh.po.symulator.Pozycja;
import agh.po.symulator.Samochod;
import agh.po.symulator.Silnik;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.Sprzeglo;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public class SamochodController {

    // Pola z panelu Samochód
    @FXML private TextField modelTextField;
    @FXML private TextField nrRejestTextField;
    @FXML private TextField wagaTextField;
    @FXML private TextField predkoscTextField;
    @FXML private TextField stanSamochoduTextField;
    @FXML private Button wlaczButton;
    @FXML private Button wylaczButton;

    // Pola z panelu Skrzynia Biegów
    @FXML private TextField skrzyniaNazwaTextField;
    @FXML private TextField skrzyniaCenaTextField;
    @FXML private TextField skrzyniaWagaTextField;
    @FXML private TextField biegTextField;
    @FXML private Button zwiekszBiegButton;
    @FXML private Button zmniejszBiegButton;

    // Pola z panelu Silnik
    @FXML private TextField silnikNazwaTextField;
    @FXML private TextField silnikCenaTextField;
    @FXML private TextField silnikWagaTextField;
    @FXML private TextField obrotyTextField;
    @FXML private Button dodajGazuButton;
    @FXML private Button ujmijGazuButton;

    // Pola z panelu Sprzęgło
    @FXML private TextField sprzegloNazwaTextField;
    @FXML private TextField sprzegloCenaTextField;
    @FXML private TextField sprzegloWagaTextField;
    @FXML private TextField stanSprzeglaTextField;
    @FXML private Button wcisnijSprzegloButton;
    @FXML private Button zwolnijSprzegloButton;

    // Górny pasek i mapa
    @FXML private ComboBox<Samochod> carComboBox;
    @FXML private Button dodajNowyButton;
    @FXML private Button usunButton;
    @FXML private TextField celXTextField;
    @FXML private TextField celYTextField;
    @FXML private Button jedzDoCeluButton;
    @FXML private Pane mapaPane;
    @FXML private VBox carVBox;
    @FXML private ImageView carImageView;

    // Model: lista samochodów oraz aktualnie wybrany samochód
    private final ObservableList<Samochod> samochody = FXCollections.observableArrayList();
    private Samochod samochod;

    @FXML
    public void initialize() {
        // Utworzenie kilku przykładowych samochodów do ComboBoxa
        Sprzeglo sprzeglo1 = new Sprzeglo("LuK", "RepSet", "Sprzęgło standard", 12.5, 1500.0);
        SkrzyniaBiegow skrzynia1 = new SkrzyniaBiegow("ZF", "6HP", "Skrzynia 6-biegowa", 65.0, 6000.0, 6, sprzeglo1);
        Silnik silnik1 = new Silnik("VW", "2.0 TDI", "Diesel 2.0", 150.0, 12000.0, 5000);
        samochody.add(new Samochod("KR 12345", "VW Golf", 220.0, silnik1, skrzynia1, new Pozycja(0.0, 0.0)));

        Sprzeglo sprzeglo2 = new Sprzeglo("Sachs", "Performance", "Sprzęgło sport", 11.0, 2400.0);
        SkrzyniaBiegow skrzynia2 = new SkrzyniaBiegow("Getrag", "7DCT", "Skrzynia 7-biegowa", 70.0, 9500.0, 7, sprzeglo2);
        Silnik silnik2 = new Silnik("Audi", "3.0 TFSI", "Benzyna 3.0", 180.0, 25000.0, 7000);
        samochody.add(new Samochod("KR 67890", "Audi A4", 250.0, silnik2, skrzynia2, new Pozycja(140.0, 80.0)));

        Sprzeglo sprzeglo3 = new Sprzeglo("Valeo", "Classic", "Sprzęgło miejskie", 9.0, 900.0);
        SkrzyniaBiegow skrzynia3 = new SkrzyniaBiegow("Fiat", "C514", "Skrzynia 5-biegowa", 48.0, 3500.0, 5, sprzeglo3);
        Silnik silnik3 = new Silnik("Fiat", "1.2 Fire", "Benzyna 1.2", 95.0, 7000.0, 6000);
        samochody.add(new Samochod("KRA 55555", "Fiat 500", 165.0, silnik3, skrzynia3, new Pozycja(260.0, 170.0)));

        // Podpięcie listy do ComboBoxa i wybór pierwszego samochodu
        carComboBox.setItems(samochody);
        carComboBox.getSelectionModel().selectFirst();
        samochod = carComboBox.getSelectionModel().getSelectedItem();

        // Reakcja na przełączenie samochodu myszką na liście
        carComboBox.setOnAction(event -> {
            samochod = carComboBox.getSelectionModel().getSelectedItem();
            refresh();
        });

        // Ikona jest już wczytana w pliku FXML, więc wystarczy odświeżyć widok
        refresh();
    }

    // --- Akcje samochodu ---

    @FXML
    private void onWlaczButton() {
        if (samochod == null) return;
        samochod.wlacz();
        refresh();
    }

    @FXML
    private void onWylaczButton() {
        if (samochod == null) return;
        samochod.wylacz();
        refresh();
    }

    // --- Akcje skrzyni biegów (z obsługą wyjątku w oknie Alert) ---

    @FXML
    private void onZwiekszBiegButton() {
        if (samochod == null) return;
        try {
            samochod.getSkrzynia().zwiekszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onZmniejszBiegButton() {
        if (samochod == null) return;
        try {
            samochod.getSkrzynia().zmniejszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    // --- Akcje silnika ---

    @FXML
    private void onDodajGazuButton() {
        if (samochod == null) return;
        samochod.getSilnik().zwiekszObroty();
        refresh();
    }

    @FXML
    private void onUjmijGazuButton() {
        if (samochod == null) return;
        samochod.getSilnik().zmniejszObroty();
        refresh();
    }

    // --- Akcje sprzęgła ---

    @FXML
    private void onWcisnijSprzegloButton() {
        if (samochod == null) return;
        samochod.getSkrzynia().getSprzeglo().wcisnij();
        refresh();
    }

    @FXML
    private void onZwolnijSprzegloButton() {
        if (samochod == null) return;
        samochod.getSkrzynia().getSprzeglo().zwolnij();
        refresh();
    }

    // --- Usuwanie wybranego samochodu (zadanie dodatkowe z części VI) ---

    @FXML
    private void onUsunButton() {
        if (samochod == null) return;
        samochody.remove(samochod);
        carComboBox.getSelectionModel().selectFirst();
        samochod = carComboBox.getSelectionModel().getSelectedItem();
        refresh();
    }
    @FXML
    private void onJedzDoCeluButton() {
        if (samochod == null) return;
        try {
            double x = Double.parseDouble(celXTextField.getText());
            double y = Double.parseDouble(celYTextField.getText());

            if (!samochod.isStanWlaczenia() || samochod.getAktPredkosc() <= 0) {
                pokazBlad("Najpierw włącz samochód, wrzuć bieg i dodaj gazu, żeby prędkość była większa od 0.");
                return;
            }

            samochod.jedzDo(new Pozycja(x, y));
            refresh();
        } catch (NumberFormatException e) {
            pokazBlad("Współrzędne celu X i Y muszą być liczbami.");
        }
    }
    // --- Odświeżanie widoku i obsługa błędów ---

    private void refresh() {
        if (samochod == null) {
            wyczyscPola();
            carVBox.setVisible(false);
            return;
        }

        carVBox.setVisible(true);

        // Dane samochodu
        modelTextField.setText(samochod.getModel());
        nrRejestTextField.setText(samochod.getNrRejest());
        wagaTextField.setText(String.valueOf(samochod.getWaga()));
        predkoscTextField.setText(String.valueOf(samochod.getAktPredkosc()));
        stanSamochoduTextField.setText(samochod.isStanWlaczenia() ? "Włączony" : "Wyłączony");

        // Wspólne pola z Komponent (nazwa, cena, waga) dla wszystkich 3 części
        SkrzyniaBiegow skrzynia = samochod.getSkrzynia();
        Silnik silnik = samochod.getSilnik();
        Sprzeglo sprzeglo = skrzynia.getSprzeglo();

        wypelnijKomponent(skrzynia, skrzyniaNazwaTextField, skrzyniaCenaTextField, skrzyniaWagaTextField);
        biegTextField.setText(String.valueOf(skrzynia.getAktBieg()));

        wypelnijKomponent(silnik, silnikNazwaTextField, silnikCenaTextField, silnikWagaTextField);
        obrotyTextField.setText(String.valueOf(silnik.getObroty()));

        wypelnijKomponent(sprzeglo, sprzegloNazwaTextField, sprzegloCenaTextField, sprzegloWagaTextField);
        stanSprzeglaTextField.setText(sprzeglo.isStanSprzegla() ? "Wciśnięte" : "Zwolnione");

        // Przesunięcie kontenera z ikoną i podpisem na pozycję samochodu z modelu
        carVBox.setTranslateX(samochod.getAktPozycja().getX());
        carVBox.setTranslateY(samochod.getAktPozycja().getY());
    }

    private void wypelnijKomponent(Komponent komponent, TextField nazwaField, TextField cenaField, TextField wagaField) {
        nazwaField.setText(komponent.getNazwa());
        cenaField.setText(String.valueOf(komponent.getCena()));
        wagaField.setText(String.valueOf(komponent.getWaga()));
    }

    private void wyczyscPola() {
        modelTextField.clear();
        nrRejestTextField.clear();
        wagaTextField.clear();
        predkoscTextField.clear();
        stanSamochoduTextField.clear();

        skrzyniaNazwaTextField.clear();
        skrzyniaCenaTextField.clear();
        skrzyniaWagaTextField.clear();
        biegTextField.clear();

        silnikNazwaTextField.clear();
        silnikCenaTextField.clear();
        silnikWagaTextField.clear();
        obrotyTextField.clear();

        sprzegloNazwaTextField.clear();
        sprzegloCenaTextField.clear();
        sprzegloWagaTextField.clear();
        stanSprzeglaTextField.clear();
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }
}