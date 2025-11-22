package br.com.tvmaze;

import br.com.tvmaze.dao.*;
import br.com.tvmaze.model.*;
import br.com.tvmaze.service.LoginService;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SerieDAO serieDAO = new SerieDAO();
        EpisodioDAO episodioDAO = new EpisodioDAO();
        PessoaDAO pessoaDAO = new PessoaDAO();
        ParticipacaoDAO participacaoDAO = new ParticipacaoDAO();

        System.out.println("===== LOGIN =====");
        System.out.println("1 - Entrar como USUÁRIO (sem senha)");
        System.out.println("2 - Entrar como ADMIN (com senha)");
        System.out.print("Escolha: ");
        int escolha = sc.nextInt();
        sc.nextLine();

        LoginService.TipoUsuario tipo;

        switch (escolha) {
            case 1 -> tipo = LoginService.TipoUsuario.COMUM;

            case 2 -> {
                System.out.print("Usuário: ");
                String usuario = sc.nextLine();
                System.out.print("Senha: ");
                String senha = sc.nextLine();
                tipo = LoginService.autenticar(usuario, senha);
                if (tipo == null) {
                    System.out.println("Usuário ou senha inválidos!");
                    return;
                }
            }

            default -> {
                System.out.println("Opção inválida!");
                return;
            }
        }

        System.out.println("\n✔ Login realizado com sucesso! Tipo: " + tipo + "\n");

        if (tipo == LoginService.TipoUsuario.ADMIN)
            menuAdmin(sc, serieDAO, episodioDAO, pessoaDAO, participacaoDAO);
        else
            menuComum(sc, serieDAO, episodioDAO);
    }

    // =============== MENU USUÁRIO ===============
    private static void menuComum(Scanner sc, SerieDAO serieDAO, EpisodioDAO episodioDAO) {
        while (true) {
            System.out.println("\n===== MENU (USUÁRIO) =====");
            System.out.println("1 - Listar séries cadastradas");
            System.out.println("2 - Listar episódios de uma série");
            System.out.println("3 - Sair");
            System.out.print("Opção: ");
            int opcao = sc.nextInt();

            switch (opcao) {
                case 1 -> {
                    List<Serie> series = serieDAO.listarTodas();
                    series.forEach(s -> System.out.println("ID: " + s.getId() + " | " + s.getNome()));
                }
                case 2 -> {
                    System.out.print("Digite o ID da série: ");
                    int idSerie = sc.nextInt();
                    List<Episodio> episodios = episodioDAO.listarPorSerie(idSerie);
                    episodios.forEach(ep ->
                            System.out.println(ep.getTemporada() + "x" + ep.getNumero() + " - " + ep.getNome()));
                }
                case 3 -> {
                    System.out.println("Finalizado.");
                    return;
                }
                default -> System.out.println("Opção inválida!");
            }
        }
    }

    // =============== MENU ADMIN ===============
    private static void menuAdmin(Scanner sc, SerieDAO serieDAO, EpisodioDAO episodioDAO,
                                  PessoaDAO pessoaDAO, ParticipacaoDAO participacaoDAO) {

        while (true) {
            System.out.println("\n===== MENU (ADMIN) =====");
            System.out.println("1 - Buscar série na API e importar tudo");
            System.out.println("2 - Listar séries cadastradas");
            System.out.println("3 - Deletar série");
            System.out.println("4 - Atualizar nome de série");
            System.out.println("5 - Sair");
            System.out.print("Opção: ");
            int opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Digite o nome da série: ");
                    String nomeBusca = sc.nextLine();
                    List<Serie> series = APIClient.buscarSeriesPorNome(nomeBusca);

                    if (series.isEmpty()) {
                        System.out.println("Nenhuma série encontrada");
                        break;
                    }

                    Serie serie = series.get(0);
                    int idSerie = serieDAO.salvar(serie);
                    System.out.println("✔ Série salva com ID: " + idSerie);

                    APIClient.buscarEpisodios(serie.getExternalId()).forEach(ep ->
                            episodioDAO.salvar(ep, idSerie)
                    );

                    APIClient.buscarElenco(serie.getExternalId()).forEach(p -> {
                        int idPessoa = pessoaDAO.salvar(p);
                        participacaoDAO.salvar(idSerie, idPessoa, p.getPersonagem());
                    });

                    System.out.println("🏁 Importação concluída!");
                }

                case 2 -> {
                    List<Serie> series = serieDAO.listarTodas();
                    series.forEach(s -> System.out.println("ID: " + s.getId() + " | " + s.getNome()));
                }

                case 3 -> {
                    System.out.print("Digite o ID da série para deletar: ");
                    int id = sc.nextInt();
                    serieDAO.deletar(id);
                }

                case 4 -> {
                    System.out.print("ID da série a atualizar: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Novo nome: ");
                    String novoNome = sc.nextLine();
                    serieDAO.atualizarNome(id, novoNome);
                }

                case 5 -> {
                    System.out.println("Finalizado.");
                    return;
                }

                default -> System.out.println("Opção inválida!");
            }
        }
    }
}
