package com.example.demoestudiantefx;

import com.example.demoestudiantefx.modelo.Estudiante;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.regex.Pattern;

public class HelloController implements Initializable {

    @FXML private TextField txtNombres;
    @FXML private TextField txtApellidos;
    @FXML private TextField txtEdad;
    @FXML private TextField txtEmail;
    @FXML private TextField txtDireccion;
    @FXML private Label lblMensaje;

    @FXML private TableView<Estudiante> tablaEstudiantes;
    @FXML private TableColumn<Estudiante, String> colNombres;
    @FXML private TableColumn<Estudiante, String> colApellidos;
    @FXML private TableColumn<Estudiante, Integer> colEdad;
    @FXML private TableColumn<Estudiante, String> colEmail;
    @FXML private TableColumn<Estudiante, String> colDireccion;

    private ObservableList<Estudiante> listaEstudiantes = FXCollections.observableArrayList();


    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // Configurar las columnas del TableView
        colNombres.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getNombres()));

        colApellidos.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getApellidos()));

        colEdad.setCellValueFactory(data ->
                new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getEdad()));

        colEmail.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getEmail()));

        colDireccion.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getDireccion()));


        tablaEstudiantes.setItems(listaEstudiantes);
        tablaEstudiantes.setPlaceholder(new Label("No hay estudainte registrados"));
    }

    @FXML
    private void guardarEstudiante() {
        try {

            lblMensaje.setText("");


            String nombres = txtNombres.getText().trim();
            String apellidos = txtApellidos.getText().trim();
            String edadTexto = txtEdad.getText().trim();
            String email = txtEmail.getText().trim();
            String direccion = txtDireccion.getText().trim();


            if (nombres.isEmpty() || apellidos.isEmpty() || edadTexto.isEmpty() ||
                    email.isEmpty() || direccion.isEmpty()) {
                mostrarError("Todos los campos son obligatorios.");
                return;
            }


            int edad;
            try {
                edad = Integer.parseInt(edadTexto);
                if (edad <= 0 || edad > 120) {
                    mostrarError("La edad debe estar entre 1 y 120.");
                    return;
                }
            } catch (NumberFormatException e) {
                mostrarError("La edad debe ser un número válido.");
                return;
            }


            if (!EMAIL_PATTERN.matcher(email).matches()) {
                mostrarError("El formato del correo electrónico no es válido.");
                return;
            }


            Estudiante nuevo = new Estudiante(nombres, apellidos, edad, email, direccion);
            listaEstudiantes.add(nuevo);


            lblMensaje.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
            lblMensaje.setText("✓ Estudiante guardado correctamente");

            limpiarCampos();

        } catch (Exception e) {
            mostrarError("Error al guardar el estudiante: " + e.getMessage());
        }
    }

    private void limpiarCampos() {
        txtNombres.clear();
        txtApellidos.clear();
        txtEdad.clear();
        txtEmail.clear();
        txtDireccion.clear();
        txtNombres.requestFocus();
    }

    private void mostrarError(String mensaje) {

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.show();


        lblMensaje.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
        lblMensaje.setText("✗ " + mensaje);
    }
}