package org.example.busuhrserver;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.util.Locale;

import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;

public class HelloController {
    @FXML
    private Label statusLabel;

    @FXML
    private ListView<Station> stationListView;

    @FXML
    private Label selectedStationLabel;

    @FXML
    private TextField stationSearchField;

    @FXML
    private TableView<Departure> departureTable;

    @FXML
    private TableColumn<Departure, String> lineColumn;

    @FXML
    private TableColumn<Departure, String> directionColumn;

    @FXML
    private TableColumn<Departure, Integer> minutesColumn;

    @FXML
    private TableColumn<Departure, Integer> secondMinutesColumn;

    @FXML
    private TableColumn<Departure, Integer> thirdMinutesColumn;


    @FXML
    private void initialize() {
        statusLabel.setText("Status: Just a test!");
        //Stationen aus .csv Datei laden
        ObservableList<Station> stations = FXCollections.observableArrayList();
        try {
            stations.addAll(StationLoader.loadStation());
        }catch (IOException e){
            statusLabel.setText("Fehler beim Laden der Stationen");
        }

        //Stationen alphabetisch sortieren
        stations.sort((s1, s2) -> s1.getName().compareToIgnoreCase(s2.getName()));


        // Stationsliste bleibt beim filtern erhalten
        FilteredList<Station> filteredStation = new FilteredList<>(stations);
        stationListView.setItems(filteredStation);

        //Suche reagiert auf die Eingabe
        stationSearchField.textProperty().addListener((observable, oldText, newText) -> {
            String search = newText.trim().toLowerCase(Locale.ROOT);

            filteredStation.setPredicate(station -> station.getName().toLowerCase(Locale.ROOT).contains(search));
        });

        //gewählte Station wird in V-Box links angezeigt
        stationListView.getSelectionModel().selectedItemProperty().addListener((observable, oldStation, newStation) -> {
            if (newStation != null) {
                selectedStationLabel.setText("Station: " + newStation);
            } else {
                selectedStationLabel.setText("Station: ");
            }
        });
        //Tabellenspalten lesen die Werte aus Departure-Objekten
        lineColumn.setCellValueFactory(new PropertyValueFactory<>("line"));
        directionColumn.setCellValueFactory(new PropertyValueFactory<>("direction"));
        minutesColumn.setCellValueFactory(new PropertyValueFactory<>("minutes"));
        secondMinutesColumn.setCellValueFactory(new PropertyValueFactory<>("secondMinutes"));
        thirdMinutesColumn.setCellValueFactory(new PropertyValueFactory<>("thirdMinutes"));
        //Dummydata
        departureTable.getItems().setAll(
                new Departure("U1", "Leopldau", 5, 12, 19),
                new Departure("17A", "Reumanplatz", 7, 12, 17),
                new Departure("U1", "Oberlaa", 3, 10, 17)
        );
    }
}
