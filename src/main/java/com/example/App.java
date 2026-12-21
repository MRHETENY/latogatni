/*
 * File: App.java
 * Author: Márton Róbert Hetény
 * Copyright: 2026, Márton Róbert Hetény
 * Group: II-E
 * Date: 2026-12-21
 * Github: https://github.com/MRHETENY/latogatni
 * Licenc: MIT
 */

package com.example;

import java.util.ArrayList;
import java.util.List;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        Label titleLabel = new Label("A program magyarországi települések adatait jeleníti meg táblázatban.");
        titleLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        List<Telepules> telepulesLista = new ArrayList<>();
        telepulesLista.add(new Telepules("Székesfehérvár", "Fejér", 170.89, 95545));
        telepulesLista.add(new Telepules("Szombathely", "Vas", 97.5, 78324));
        telepulesLista.add(new Telepules("Sopron", "Győr-Moson-Sopron", 169.04, 62900));
        telepulesLista.add(new Telepules("Zalaegerszeg", "Zala", 102.42, 55470));
        telepulesLista.add(new Telepules("Sárvár", "Vas", 64.65, 15072));
        telepulesLista.add(new Telepules("Lenti", "Zala", 73.79, 7348));
        telepulesLista.add(new Telepules("Zalakaros", "Zala", 17.17, 1936));

        Telepules[] telepulesTomb = telepulesLista.toArray(new Telepules[0]);

        TableView<Telepules> table = new TableView<>();

        TableColumn<Telepules, String> nevCol = new TableColumn<>("Név");
        nevCol.setCellValueFactory(new PropertyValueFactory<>("nev"));
        nevCol.setPrefWidth(150);

        TableColumn<Telepules, String> megyeCol = new TableColumn<>("Megye");
        megyeCol.setCellValueFactory(new PropertyValueFactory<>("megye"));
        megyeCol.setPrefWidth(160);

        TableColumn<Telepules, Double> teruletCol = new TableColumn<>("Terület (km²)");
        teruletCol.setCellValueFactory(new PropertyValueFactory<>("terulet"));
        teruletCol.setPrefWidth(120);

        TableColumn<Telepules, Integer> nepessegCol = new TableColumn<>("Népesség (fő)");
        nepessegCol.setCellValueFactory(new PropertyValueFactory<>("nepesseg"));
        nepessegCol.setPrefWidth(120);

        table.getColumns().add(nevCol);
        table.getColumns().add(megyeCol);
        table.getColumns().add(teruletCol);
        table.getColumns().add(nepessegCol);

        ObservableList<Telepules> adatok = FXCollections.observableArrayList(telepulesTomb);
        table.setItems(adatok);

        Button nevjegyBtn = new Button("Névjegy");
        nevjegyBtn.setOnAction(e -> {
            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setTitle("Névjegy");
            alert.setHeaderText("Települések nyilvántartása (Feladat 0104)");
            alert.setContentText(
                "Név: Márton Róbert Hetény\n" +
                "Csoport: II-E\n" +
                "Készítés dátuma: 2026-12-21\n" +
                "Verzió: 1.0"
            );
            alert.showAndWait();
        });

        Button kilepesBtn = new Button("Kilépés");
        kilepesBtn.setOnAction(e -> Platform.exit());

        HBox gombSor = new HBox(15, nevjegyBtn, kilepesBtn);
        gombSor.setAlignment(Pos.CENTER_RIGHT);

        VBox root = new VBox(15, titleLabel, table, gombSor);
        root.setPadding(new Insets(15));

        Scene scene = new Scene(root, 600, 400);
        stage.setTitle("Látogatni érdemes települések");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}