package dao;

import model.Produit;

import java.util.List;

public interface ProduitDAO {
    void ajouter(Produit produit);

    List<Produit> listerTous();

    void modifier(Produit produit);

    void supprimer(int id);
}