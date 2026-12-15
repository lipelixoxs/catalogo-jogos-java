package controller;

import dao.JogoDAO;
import java.util.List;
import model.Jogo;

public class JogoController {

    JogoDAO dao = new JogoDAO();

    public void inserirJogo(String nome, String genero, float preco, String plataforma) {
        dao.inserir(new Jogo(nome, genero, plataforma, preco));
    }

    public Jogo buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    public List<Jogo> listarTodos() {
        return dao.listarTodos();
    }

    public void atualizarPreco(int id, float preco) {
        dao.atualizarPreco(id, preco);
    }

    public void deletar(int id) {
        dao.deletar(id);
    }
}