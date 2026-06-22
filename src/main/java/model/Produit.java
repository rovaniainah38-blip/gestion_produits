package model;

import javafx.beans.property.*;

public class Produit {
    private final IntegerProperty id = new SimpleIntegerProperty();
    private final StringProperty nom = new SimpleStringProperty();
    private final DoubleProperty prix = new SimpleDoubleProperty();
    private final IntegerProperty quantiteStock = new SimpleIntegerProperty();
    private final BooleanProperty disponible = new SimpleBooleanProperty();

    // 1. IRETO CONSTRUCTOR ROA IRETO NO TSY MAINTSY APIDIRINA MARETIKA
    public Produit() {
        // Constructor banga ilain'ny DAO listerTous() sy ny famoronana entana vaovao
    }

    public Produit(int id, String nom, double prix, int quantiteStock, boolean disponible) {
        setId(id);
        setNom(nom);
        setPrix(prix);
        setQuantiteStock(quantiteStock);
        setDisponible(disponible);
    }

    // 2. GETTERS & SETTERS (PROPERTIES)
    public int getId() {
        return id.get();
    }

    public IntegerProperty idProperty() {
        return id;
    }

    public void setId(int id) {
        this.id.set(id);
    }

    public String getNom() {
        return nom.get();
    }

    public StringProperty nomProperty() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom.set(nom);
    }

    public double getPrix() {
        return prix.get();
    }

    public DoubleProperty prixProperty() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix.set(prix);
    }

    public int getQuantiteStock() {
        return quantiteStock.get();
    }

    public IntegerProperty quantiteStockProperty() {
        return quantiteStock;
    }

    public void setQuantiteStock(int quantiteStock) {
        this.quantiteStock.set(quantiteStock);
    }

    public boolean isDisponible() {
        return disponible.get();
    }

    public BooleanProperty disponibleProperty() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible.set(disponible);
    }
}