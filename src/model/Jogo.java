package model;

public class Jogo {
    private int id;
    private String nome;
    private String genero;
    private String plataforma;
    private float preco;

    @Override
    public String toString() {
        return "Jogo{" + "id=" + id + ", nome=" + nome + ", genero=" + genero + ", plataforma=" + plataforma + ", preco=" + preco + '}';
    }

    public Jogo() {
    }

    public Jogo(int id, String nome, String genero, String plataforma, float preco) {
        this.id = id;
        this.nome = nome;
        this.genero = genero;
        this.plataforma = plataforma;
        this.preco = preco;
    }

    public Jogo(String nome, String genero, String plataforma, float preco) {
        this.nome = nome;
        this.genero = genero;
        this.plataforma = plataforma;
        this.preco = preco;
    }

    
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public float getPreco() {
        return preco;
    }

    public void setPreco(float preco) {
        this.preco = preco;
    }
    
}
