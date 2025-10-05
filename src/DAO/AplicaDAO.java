package DAO;

import ConectDb.ConnectionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class AplicaDAO {
    static Scanner sc = new Scanner(System.in);
    static int id_user;
    static int id_cript;
    static int valor_cript;




    public static void criarAplicacao() {
        DAO.UsuariDAO.listarUsuarios();

        System.out.println("Selecione um id de uma investidor:");
        id_user = sc.nextInt();

        DAO.CriptoDAO.listarCriptomoedas();

        System.out.println("Selecione um id de uma investidor:");
        id_cript = sc.nextInt();

        System.out.println("Qual o valor que vc quer investir:");
        valor_cript = sc.nextInt();

        cadastrarInvestimentonoBanco();

    }

    public static void cadastrarInvestimentonoBanco() {

        try (Connection conn = ConnectionFactory.getConnection()) {

            String sql = "INSERT INTO APLICACAO (ID_USUARIO, ID_CRIPT, VALORINVESTIDO) VALUES (?, ?, ?)";

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, id_user);
                ps.setInt(2, id_cript);
                ps.setInt(3, valor_cript);
                int linhas = ps.executeUpdate();
                System.out.println(linhas + " investimento registrado no banco.");
            }
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar investimento no banco: " + e.getMessage());
        }
    }


    public static void listarAplicacoes() {
        String sql = "SELECT ID_APLICACAO, ID_USUARIO, ID_CRIPT, VALORINVESTIDO FROM APLICACAO";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n=== Lista de Aplicações ===");

            boolean encontrou = false;
            while (rs.next()) {
                encontrou = true;
                int id = rs.getInt("ID_APLICACAO");
                int id_user = rs.getInt("ID_USUARIO");
                int id_cript = rs.getInt("ID_CRIPT");
                int valor = rs.getInt("VALORINVESTIDO");

                System.out.printf("ID: %d | Nome: %d | CPF: %d | Telefone: R$ %d \n",
                        id, id_user, id_cript, valor);
            }

            if (!encontrou) {
                System.out.println("Nenhum Investimento encontrado!");
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar investimentos: " + e.getMessage());
        }
    }

    public static  void excluirAplicaccao(){

        listarAplicacoes();

        System.out.print("\nInforme o numero da aplicação para excluir: ");
        int apl = sc.nextInt();


        String sql = "DELETE FROM APLICACAO WHERE ID_APLICACAO = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, apl);

            int linhas = ps.executeUpdate();

            if (linhas > 0) {
                System.out.println("Aplicação deletada com sucesso!");
            } else {
                System.out.println("Nenhuma aplicação encontrada com esse ID.");
            }

        } catch (SQLException e) {
            System.err.println("Erro ao deletar aplicação: " + e.getMessage());
        }

    }



}
