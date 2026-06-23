/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package spendingtracker.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import spendingtracker.database.DatabaseConnection;

/**
 *
 * @author Jas Singh
 */
public class CategoryDAO {

  public void deleteCategories(String[] categories) throws SQLException {
    if (categories == null) {
      return;
    }

    String query = "DELETE FROM categories WHERE category = ?";

    try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(query)) {
      for (String category : categories) {
        preparedStatement.setString(1, category);
        preparedStatement.executeUpdate();
      }
    }
  }

  public void insertCategory(String category) throws SQLException {
    if (category == null) {
      return;
    }

    String query = "INSERT INTO categories (category) VALUES (?)";

    try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(query)) {
      preparedStatement.setString(1, category);
      preparedStatement.executeUpdate();
    }
  }

  public List<String> getCategories() throws SQLException {
    List<String> result = new ArrayList<>();
    String query = "SELECT category FROM categories ORDER BY category ASC";

    try (Connection connection = DatabaseConnection.getConnection(); Statement statement = connection.createStatement()) {
      ResultSet res = statement.executeQuery(query);

      while (res.next()) {
        String category = res.getString("category");
        result.add(category);
      }

      return result;
    }
  }
}
