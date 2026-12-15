package view;

import controller.JogoController;
import java.util.List;
import java.util.Scanner;
import model.Jogo;

public class JogoView {

    public void MenuInicial() {

        Scanner sc = new Scanner(System.in);
        JogoController controller = new JogoController();

        int opc;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Inserir jogo");
            System.out.println("2 - Buscar por ID");
            System.out.println("3 - Listar todos");
            System.out.println("4 - Atualizar preço");
            System.out.println("5 - Deletar jogo");
            System.out.println("0 - Sair");

            opc = sc.nextInt();
            sc.nextLine();

            switch (opc) {

                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Genero: ");
                    String genero = sc.nextLine();

                    System.out.print("Preço: ");
                    float preco = sc.nextFloat();
                    sc.nextLine();

                    System.out.print("Plataforma: ");
                    String plataforma = sc.nextLine();

                    controller.inserirJogo(nome, genero, preco, plataforma);
                    break;

                case 2:
                    System.out.print("ID: ");
                    int id = sc.nextInt();

                    Jogo jogo = controller.buscarPorId(id);

                    if (jogo != null)
                        System.out.println(jogo);
                    else
                        System.out.println("Jogo não encontrado");
                    break;

                case 3:
                    List<Jogo> lista = controller.listarTodos();
                    lista.forEach(System.out::println);
                    break;

                case 4:
                    System.out.print("ID: ");
                    int idAtualizar = sc.nextInt();

                    System.out.print("Novo preço: ");
                    float novoPreco = sc.nextFloat();

                    controller.atualizarPreco(idAtualizar, novoPreco);
                    break;

                case 5:
                    System.out.print("ID: ");
                    int idDelete = sc.nextInt();

                    controller.deletar(idDelete);
                    break;
            }

        } while (opc != 0);
    }
}