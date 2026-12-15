package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Jogo;

public class JogoDAO {

    public void inserir(Jogo jogo) {

        String sql = "INSERT INTO jogo (nome, genero, preco, plataforma) VALUES (?, ?, ?, ?)";

        try (Connection connection = new ConnectionFactory().conectar();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, jogo.getNome());
            stmt.setString(2, jogo.getGenero());
            stmt.setFloat(3, jogo.getPreco());
            stmt.setString(4, jogo.getPlataforma());

            stmt.executeUpdate();
            System.out.println("Jogo cadastrado com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao inserir: " + e.getMessage());
        }
    }

    public Jogo buscarPorId(int id) {

        String sql = "SELECT * FROM jogo WHERE id=?";

        try (Connection connection = new ConnectionFactory().conectar();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Jogo(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("genero"),
                        rs.getString("plataforma"),
                        rs.getFloat("preco")
                );
            }

        } catch (SQLException e) {
            System.out.println("Erro ao buscar: " + e.getMessage());
        }

        return null;
    }

    public List<Jogo> listarTodos() {

        List<Jogo> lista = new ArrayList<>();
        String sql = "SELECT * FROM jogo";

        try (Connection connection = new ConnectionFactory().conectar();
             PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Jogo(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("genero"),
                        rs.getString("plataforma"),
                        rs.getFloat("preco")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar: " + e.getMessage());
        }

        return lista;
    }

    public void atualizarPreco(int id, float novoPreco) {

        String sql = "UPDATE jogo SET preco=? WHERE id=?";

        try (Connection connection = new ConnectionFactory().conectar();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setFloat(1, novoPreco);
            stmt.setInt(2, id);

            stmt.executeUpdate();
            System.out.println("Preço atualizado!");

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar: " + e.getMessage());
        }
    }

    public void deletar(int id) {

        String sql = "DELETE FROM jogo WHERE id=?";

        try (Connection connection = new ConnectionFactory().conectar();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

            System.out.println("Jogo deletado!");

        } catch (SQLException e) {
            System.out.println("Erro ao deletar: " + e.getMessage());
        }
    }
}