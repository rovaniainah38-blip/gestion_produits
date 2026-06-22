package controller;

import dao.ProduitDAO;
import dao.ProduitDAOImpl;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import model.Produit;

import java.util.List;

public class ProduitController {

    @FXML private HBox mainContainer;
    @FXML private HBox navProduits;
    @FXML private HBox navStats;

    @FXML private VBox viewProduits;
    @FXML private VBox viewStats;

    @FXML private Label lblTotal;
    @FXML private Label lblDispo;
    @FXML private Label lblRupture;

    @FXML private TableView<Produit> tableProduits;
    @FXML private TableColumn<Produit, Integer> colId;
    @FXML private TableColumn<Produit, String> colNom;
    @FXML private TableColumn<Produit, Double> colPrix;
    @FXML private TableColumn<Produit, Integer> colStock;
    @FXML private TableColumn<Produit, Boolean> colDispo; // Nampiana ity

    @FXML private TextField txtNom;
    @FXML private TextField txtPrix;
    @FXML private TextField txtStock;
    @FXML private CheckBox chkDispo;

    @FXML private BarChart<String, Number> barChartStock;

    private final ProduitDAO produitDAO = new ProduitDAOImpl();
    private final ObservableList<Produit> produitList = FXCollections.observableArrayList();
    private boolean isDarkMode = false;

    @FXML
    public void initialize() {
        // Fampifandraisana ny tsanganana rehetra (columns) amin'ny model
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colPrix.setCellValueFactory(new PropertyValueFactory<>("prix"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("quantiteStock"));
        if (colDispo != null) {
            colDispo.setCellValueFactory(new PropertyValueFactory<>("disponible"));
        }

        // Rehefa misy manindry andalana iray ao amin'ny tabilao dia mameno ny formulaire
        tableProduits.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtNom.setText(newSelection.getNom());
                txtPrix.setText(String.valueOf(newSelection.getPrix()));
                txtStock.setText(String.valueOf(newSelection.getQuantiteStock()));
                chkDispo.setSelected(newSelection.isDisponible());
            }
        });

        refreshTable();
    }

    @FXML
    private void refreshTable() {
        try {
            produitList.clear();
            List<Produit> produits = produitDAO.listerTous();
            if (produits != null) {
                produitList.addAll(produits);
                tableProduits.setItems(produitList);
                updateStatistics();
            }
        } catch (Exception e) {
            showAlert("Erreur", "Impossible de charger les données.", Alert.AlertType.ERROR);
        }
    }

    private void updateStatistics() {
        int total = produitList.size();
        long dispo = produitList.stream().filter(Produit::isDisponible).count();
        long rupture = produitList.stream().filter(p -> p.getQuantiteStock() <= 0).count();

        lblTotal.setText(String.valueOf(total));
        lblDispo.setText(String.valueOf(dispo));
        lblRupture.setText(String.valueOf(rupture));
    }

    @FXML
    private void handleAjouter() {
        if (txtNom.getText().isEmpty() || txtPrix.getText().isEmpty() || txtStock.getText().isEmpty()) {
            showAlert("Erreur", "Veuillez remplir tous les champs !", Alert.AlertType.WARNING);
            return;
        }
        try {
            Produit p = new Produit();
            p.setNom(txtNom.getText());
            p.setPrix(Double.parseDouble(txtPrix.getText()));
            p.setQuantiteStock(Integer.parseInt(txtStock.getText()));
            p.setDisponible(chkDispo.isSelected());

            produitDAO.ajouter(p);
            refreshTable();
            handleVider();
        } catch (NumberFormatException e) {
            showAlert("Erreur", "Format numérique invalide !", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void handleModifier() {
        // Maka ny andalana voatendry eo amin'ny tabilao
        Produit selected = tableProduits.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert("Sélection requise", "Veuillez d'abord sélectionner un produit dans le tableau !", Alert.AlertType.WARNING);
            return;
        }

        if (txtNom.getText().isEmpty() || txtPrix.getText().isEmpty() || txtStock.getText().isEmpty()) {
            showAlert("Erreur", "Veuillez remplir tous les champs !", Alert.AlertType.WARNING);
            return;
        }

        try {
            // Manova ny soatoavin'ilay entana voafantina
            selected.setNom(txtNom.getText());
            selected.setPrix(Double.parseDouble(txtPrix.getText()));
            selected.setQuantiteStock(Integer.parseInt(txtStock.getText()));
            selected.setDisponible(chkDispo.isSelected());

            // Antsoina ny DAO hanova azy any amin'ny MySQL
            produitDAO.modifier(selected);
            refreshTable(); // Manavao ny tabilao eo noho eo
            handleVider();  // Mamafa ny formulaire
            showAlert("Succès", "Produit modifié avec succès !", Alert.AlertType.INFORMATION);
        } catch (NumberFormatException e) {
            showAlert("Erreur", "Format numérique invalide !", Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void handleSupprimer() {
        Produit selected = tableProduits.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Sélection requise", "Veuillez d'abord sélectionner un produit à supprimer !", Alert.AlertType.WARNING);
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Voulez-vous vraiment supprimer " + selected.getNom() + " ?", ButtonType.YES, ButtonType.NO);
        alert.showAndWait();

        if (alert.getResult() == ButtonType.YES) {
            produitDAO.supprimer(selected.getId());
            refreshTable();
            handleVider();
        }
    }

    @FXML
    private void handleVider() {
        txtNom.clear();
        txtPrix.clear();
        txtStock.clear();
        chkDispo.setSelected(true);
        tableProduits.getSelectionModel().clearSelection();
    }

    @FXML
    private void handleAfficherProduits() {
        viewProduits.setVisible(true);
        viewStats.setVisible(false);
        navProduits.getStyleClass().add("nav-item--active");
        navStats.getStyleClass().remove("nav-item--active");
    }

    @FXML
    private void handleAfficherStats() {
        viewProduits.setVisible(false);
        viewStats.setVisible(true);
        navStats.getStyleClass().add("nav-item--active");
        navProduits.getStyleClass().remove("nav-item--active");
        generateBarChart();
    }

    private void generateBarChart() {
        barChartStock.getData().clear();
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Articles");
        for (Produit p : produitList) {
            series.getData().add(new XYChart.Data<>(p.getNom(), p.getQuantiteStock()));
        }
        barChartStock.getData().add(series);
    }

    @FXML
    private void handleToggleTheme() {
        if (mainContainer != null && mainContainer.getScene() != null) {
            Parent root = mainContainer.getScene().getRoot();
            if (isDarkMode) {
                root.getStyleClass().remove("dark");
                root.getStyleClass().add("light");
                isDarkMode = false;
            } else {
                root.getStyleClass().remove("light");
                root.getStyleClass().add("dark");
                isDarkMode = true;
            }
        }
    }

    private void showAlert(String title, String content, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}