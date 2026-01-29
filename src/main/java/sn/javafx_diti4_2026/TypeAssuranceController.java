package sn.javafx_diti4_2026;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import sn.javafx_diti4_2026.Entity.TypeAssurance;
import sn.javafx_diti4_2026.repository.TypeAssuranceRepository;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class TypeAssuranceController implements Initializable {

    private TypeAssuranceRepository repository;
    private ObservableList<TypeAssurance> allTypes;
    private TypeAssurance selectedType = null;

    @FXML
    private TextField libelleField;

    @FXML
    private TableView<TypeAssurance> typeTable;

    @FXML
    private TableColumn<TypeAssurance, Integer> idCol;

    @FXML
    private TableColumn<TypeAssurance, String> libelleCol;

    @FXML
    private Button retourbtn;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        repository = new TypeAssuranceRepository();

        printAllTypes();
        setupSelectionListener();
    }

    private void printAllTypes() {
        List<TypeAssurance> types = repository.findAll();
        allTypes = FXCollections.observableList(types);

        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        libelleCol.setCellValueFactory(new PropertyValueFactory<>("label"));

        typeTable.setItems(allTypes);
    }

    private void setupSelectionListener() {
        typeTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> {
                    if (newVal != null) {
                        selectedType = newVal;
                        libelleField.setText(newVal.getLabel());
                    }
                }
        );
    }

    @FXML
    void goBack(ActionEvent event) {
        Stage stage = (Stage) retourbtn.getScene().getWindow();
        stage.close();
    }
    @FXML
    void addType(ActionEvent event) {

        TypeAssurance type = new TypeAssurance(libelleField.getText());
        repository.insert(type);

        printAllTypes();
        clear();
    }

    @FXML
    void editType(ActionEvent event) {

        selectedType.setLabel(libelleField.getText());
        repository.update(selectedType);

        printAllTypes();
        clear();
    }

    @FXML
    void deleteType(ActionEvent event) {

        repository.delete(selectedType.getId());

        printAllTypes();
        clear();
    }

    private void clear() {
        libelleField.setText("");
    }


    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
