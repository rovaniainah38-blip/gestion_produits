package dao;

import config.DbConnexion;
import model.Produit;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProduitDAOImpl implements ProduitDAO {

    @Override
    public List<Produit> listerTous() {
        List<Produit> produits = new ArrayList<>();
        String sql = "SELECT * FROM produits";
        try (Connection conn = DbConnexion.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Produit p = new Produit();
                p.setId(rs.getInt("id"));
                p.setNom(rs.getString("nom"));
                p.setPrix(rs.getDouble("prix"));
                p.setQuantiteStock(rs.getInt("quantite_stock"));
                p.setDisponible(rs.getBoolean("disponible"));
                produits.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return produits;
    }

    @Override
    public void ajouter(Produit p) {
        String sql = "INSERT INTO produits (nom, prix, quantite_stock, disponible) VALUES (?, ?, ?, ?)";
        try (Connection conn = DbConnexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, p.getNom());
            pstmt.setDouble(2, p.getPrix());
            pstmt.setInt(3, p.getQuantiteStock());
            pstmt.setBoolean(4, p.isDisponible());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void modifier(Produit p) {
        String sql = "UPDATE produits SET nom = ?, prix = ?, quantite_stock = ?, disponible = ? WHERE id = ?";
        try (Connection conn = DbConnexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, p.getNom());
            pstmt.setDouble(2, p.getPrix());
            pstmt.setInt(3, p.getQuantiteStock());
            pstmt.setBoolean(4, p.isDisponible());
            pstmt.setInt(5, p.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void supprimer(int id) {
        String sql = "DELETE FROM produits WHERE id = ?";
        try (Connection conn = DbConnexion.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}