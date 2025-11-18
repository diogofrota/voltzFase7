import model.Aplicacao;
import model.Criptomoeda;
import model.Usuario;


import java.util.*;

public class Main {
    static List<Usuario> usuarios = new ArrayList<>();
    static List<Aplicacao> aplicacoes = new ArrayList<>();
    static List<Criptomoeda> criptomoedas = new ArrayList<>();
    static Map<Usuario, List<Aplicacao>> historicoAplicacoes = new HashMap<>();
    static Map<Criptomoeda, Double> cotacoes = new HashMap<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        loopPrincipal();
    }


    // ====================== LOOP PRINCIPAL ======================

    private static void loopPrincipal() {
        while (true) {
            System.out.println("\n==== MENU PRINCIPAL ====");
            System.out.println("1) Usuário");
            System.out.println("2) Criptomoeda");
            System.out.println("3) Aplicação ");
            System.out.println("0) Sair");
            System.out.print("Escolha: ");

            int opc = scanner.nextInt();
            switch (opc) {
                case 1 -> menuUsuario();
                case 2 -> menuCriptomoeda();
                case 3 -> menuAplicacao();
                case 0 -> {
                    System.out.println("Saindo. Até mais!");
                    return;
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }


    // ====================== SUBMENU USUÁRIO ======================

    private static void menuUsuario() {
        while (true) {
            System.out.println("\n------- Usuário -------");
            System.out.println("1) Criar");
            System.out.println("2) Listar");
            System.out.println("3) Atualizar (telefone)");
            System.out.println("4) Remover");
            System.out.println("5) Buscar usuário pelo CPF: ");
            System.out.println("0) Voltar");
            System.out.print("Escolha: ");

            int opc = scanner.nextInt();
            switch (opc) {
                case 1 -> DAO.UsuariDAO.cadastrarUsuario();
                case 2 -> DAO.UsuariDAO.listarUsuarios();
                case 3 -> DAO.UsuariDAO.atualizarTelefoneUsuario();
                case 4 -> DAO.UsuariDAO.excluirUsuario();
                case 5 -> DAO.UsuariDAO.buscarUsuarioPorCPF();
                case 0 -> {
                    return;
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }


    // ====================== SUBMENU CRIPTOMOEDA ======================

    private static void menuCriptomoeda() {
        while (true) {
            System.out.println("\n------- Criptomoeda -------");
            System.out.println("1) Criar");
            System.out.println("2) Listar");
            System.out.println("3) Atualizar");
            System.out.println("4) Remover");
            System.out.println("5) Buscar Cripto pela Sigla: ");
            System.out.println("0) Voltar");
            System.out.print("Escolha: ");

            int opc = scanner.nextInt();
            switch (opc) {
                case 1 -> DAO.CriptoDAO.cadastrarCriptomoeda();
                case 2 -> DAO.CriptoDAO.listarCriptomoedas();
                case 3 -> DAO.CriptoDAO.atualizarPrecoCriptomoeda();
                case 4 -> DAO.CriptoDAO.excluirCriptomoeda();
                case 5 -> DAO.CriptoDAO.buscarCriptomoedaPorSigla();
                case 0 -> {
                    return;
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    // ====================== SUBMENU APLICAÇÃO ======================

    private static void menuAplicacao() {
        while (true) {
            System.out.println("\n------- Aplicação -------");
            System.out.println("1) Criar");
            System.out.println("2) Listar");
            System.out.println("3) Remover");
            System.out.println("0) Voltar");
            System.out.print("Escolha: ");

            int opc = scanner.nextInt();
            switch (opc) {
                case 1 -> DAO.AplicaDAO.criarAplicacao();
                case 2 -> DAO.AplicaDAO.listarAplicacoes();
                case 3 -> DAO.AplicaDAO.excluirAplicaccao();
                case 0 -> { return; }
                default -> System.out.println("Opção inválida.");
            }
        }
    }
}

