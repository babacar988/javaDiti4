package sn.javafx_diti4_2026;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import sn.javafx_diti4_2026.Entity.Assurance;
import sn.javafx_diti4_2026.Entity.TypeAssurance;
import sn.javafx_diti4_2026.repository.AssuranceRepository;
import sn.javafx_diti4_2026.repository.TypeAssuranceRepository;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class HelloController implements Initializable {

    private AssuranceRepository assuranceRepository;
    private TypeAssuranceRepository typeAssuranceRepository;
    private ObservableList<Assurance> allAssurances;
    private Assurance selectedAssurance = null;


    @FXML
    private Button add;

    @FXML
    private Button clearr;

    @FXML
    private Button delete;

    @FXML
    private Button edit;

    @FXML
    private Button type;

    @FXML
    private TableColumn<?, ?> id_tab;

    @FXML
    private TextField montant;

    @FXML
    private TableColumn<?, ?> montant_tab;

    @FXML
    private TextField nomClient;

    @FXML
    private TableColumn<?, ?> nom_tab;

    @FXML
    private TableColumn<?, ?> numero_tab;

    @FXML
    private TableView<Assurance> tab_assurance;

    @FXML
    private TextField searchField;

    @FXML
    private ComboBox<TypeAssurance> typeComboBox;


    public HelloController() {
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        this.assuranceRepository = new AssuranceRepository();
        this.typeAssuranceRepository = new TypeAssuranceRepository();
        searchField.textProperty().addListener((obs, oldValue, newValue) -> {
            rechercherAssurance(newValue);
        });

        printAllAssurance();
        loadTypeAssurances();
        setupTableSelectionListener();

    }

    public void printAllAssurance() {
        allAssurances = assuranceRepository.findAll(); // récupération DB

        id_tab.setCellValueFactory(new PropertyValueFactory<>("id"));
        montant_tab.setCellValueFactory(new PropertyValueFactory<>("montant"));
        nom_tab.setCellValueFactory(new PropertyValueFactory<>("nomClient"));
        numero_tab.setCellValueFactory(new PropertyValueFactory<>("numero"));

        tab_assurance.setItems(allAssurances);
    }

    private void loadTypeAssurances() {
        List<TypeAssurance> types = typeAssuranceRepository.findAll();
        ObservableList<TypeAssurance> typesList = FXCollections.observableArrayList(types);
        typeComboBox.setItems(typesList);
    }

    private void setupTableSelectionListener() {
        tab_assurance.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> {
                    if (newValue != null) {
                        selectedAssurance = newValue;
                        populateFieldsFromSelection(newValue);
                    }
                });
    }

    private void populateFieldsFromSelection(Assurance assurance) {
        nomClient.setText(assurance.getNomClient());
        montant.setText(String.valueOf(assurance.getMontant()));
    }

    @FXML
    void deleteAssurance(ActionEvent event) {
        int id = tab_assurance.getSelectionModel().getSelectedItem().getId();
        assuranceRepository.delete(id);
        printAllAssurance();
    }

    @FXML
    void addAssurance(ActionEvent event) {

        Assurance assurance = new Assurance(
                nomClient.getText(),
                Double.parseDouble(montant.getText())
        );

        assuranceRepository.insert(assurance);

        printAllAssurance();
        clearField(event);
    }


    @FXML
    void clearField(ActionEvent event) {
        nomClient.setText("");
        montant.setText("");
    }

    private void rechercherAssurance(String motCle) {

        if (motCle == null || motCle.isEmpty()) {
            tab_assurance.setItems(allAssurances);
            return;
        }

        ObservableList<Assurance> filteredList = FXCollections.observableArrayList();

        for (Assurance assurance : allAssurances) {
            if (assurance.getNomClient().toLowerCase()
                    .contains(motCle.toLowerCase())) {
                filteredList.add(assurance);
            }
        }

        tab_assurance.setItems(filteredList);
    }

    public void openTypeAssurance(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("type_assurance.fxml")
            );
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle("Gestion Type Assurance");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
