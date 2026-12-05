package org.example.busuhrserver;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.scene.control.TextField;

import java.util.Locale;

import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;

public class HelloController {
    @FXML
    private Label statusLabel;

    @FXML
    private ListView<String> stationListView;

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
    private void initialize() {
        statusLabel.setText("Status: Just a test!");
        //Beispiel zum Testen
        ObservableList<String> stations = FXCollections.observableArrayList(
                "Oberlaa",
                "Neulaa",
                "Alaudagasse",
                "Altes Landgut",
                "Troststraße",
                "Reumannplatz",
                "Keplerplatz",
                "Hauptbahnhof (Südtiroler Platz–Hauptbahnhof)",
                "Taubstummengasse",
                "Karlsplatz (Umstieg zu U2, U4)", "Stephansplatz (Umstieg zu U3)",
                "Schwedenplatz (Umstieg zu U4)",
                "Nestroyplatz",
                "Praterstern (Umstieg zu U2, S-Bahn)",
                "Vorgartenstraße",
                "Donauinsel",
                "Kaisermühlen – Vienna International Centre",
                "Alte Donau",
                "Kagran",
                "Kagraner Platz",
                "Rennbahnweg",
                "Aderklaaer Straße",
                "Großfeldsiedlung",
                "Leopoldau (Umstieg zu S-Bahn)"
        );
        // Stationsliste bleibt beim filtern erhalten
        FilteredList<String> filteredStation = new FilteredList<>(stations);
        stationListView.setItems(filteredStation);

        //Suche reagiert auf die Eingabe
        stationSearchField.textProperty().addListener((observable, oldText, newText) -> {
            String search = newText.trim().toLowerCase(Locale.ROOT);

            filteredStation.setPredicate(station -> station.toLowerCase(Locale.ROOT).contains(search));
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
        //Dummydata
        departureTable.getItems().setAll(
                new Departure("U1", "Leopldau", 5),
                new Departure("U1", "Leopoldau", 12),
                new Departure("17A", "Reumanplatz", 7)
        );
    }
}
