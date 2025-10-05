package DAO;

import ConectDb.ConnectionFactory;
import model.Aplicacao;
import model.Criptomoeda;
import model.Usuario;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

public class  CriptoDAO {
    static List<Usuario> usuarios = new ArrayList<>();
    static List<Aplicacao> aplicacoes = new ArrayList<>();
    static List<Criptomoeda> criptomoedas = new ArrayList<>();
    static Map<Usuario, List<Aplicacao>> historicoAplicacoes = new HashMap<>();
    static Map<Criptomoeda, Double> cotacoes = new HashMap<>();
    static Scanner scanner = new Scanner(System.in);



    public static void cadastrarCriptomoeda() {

        System.out.print("Nome da criptomoeda: ");
        String nome = scanner.nextLine();

        System.out.print("Sigla: ");
        String sigla = scanner.nextLine();

        System.out.print("Valor atual (R$): ");
        double valor = scanner.nextDouble();
        scanner.nextLine();

        // --- ABRE CONEXÃO AQUI ---
        try (Connection conn = ConnectionFactory.getConnection()) {
            // Se quiser apenas testar:
            System.out.println("Conectado ao Oracle!");

            // Se já quiser persistir no BD:
            String sql = "INSERT INTO CRIPTOMOEDA (NOME, SIGLA, VALOR_ATUAL) VALUES (?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, nome);
                ps.setString(2, sigla);
                ps.setBigDecimal(3, BigDecimal.valueOf(valor));
                int linhas = ps.executeUpdate();
                System.out.println(linhas + " registro(s) inserido(s) no banco.");
            }
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar no banco: " + e.getMessage());
        }

        // Se você também mantém a lista em memória:
        // model.Criptomoeda nova = new model.Criptomoeda(nome, sigla, valor);
        // criptomoedas.add(nova);
        // cotacoes.put(nova, valor);

        System.out.println("model.Criptomoeda cadastrada com sucesso!");


    }

    public static void atualizarPrecoCriptomoeda() {
        System.out.print("Informe a SIGLA da cripto: ");
        String sigla = scanner.nextLine();

        System.out.print("Novo valor (R$): ");
        double novoValor = scanner.nextDouble();
        scanner.nextLine(); // consome o \n

        String sql = "UPDATE CRIPTOMOEDA SET VALOR_ATUAL = ? WHERE UPPER(SIGLA) = UPPER(?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setBigDecimal(1, BigDecimal.valueOf(novoValor));
            ps.setString(2, sigla);

            int linhas = ps.executeUpdate();

            if (linhas == 0) {
                System.out.println("Nenhuma criptomoeda encontrada com a sigla: " + sigla);
            } else {
                System.out.println("Preço atualizado com sucesso para " + sigla + "!");
            }

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar preço: " + e.getMessage());
        }
    }



    public static  void excluirCriptomoeda(){
        System.out.print("Informe a SIGLA da cripto para excluir: ");
        String sigla = scanner.nextLine();

        String sql = "DELETE FROM CRIPTOMOEDA WHERE UPPER(SIGLA) = UPPER(?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, sigla);

            int linhas = ps.executeUpdate();

            if (linhas == 0) {
                System.out.println("Nenhuma criptomoeda encontrada com a sigla: " + sigla);
            } else {
                System.out.println("model.Criptomoeda " + sigla + " excluída com sucesso!");
            }

        } catch (SQLException e) {
            System.err.println("Erro ao excluir criptomoeda: " + e.getMessage());
        }

    }


    public static void listarCriptomoedas() {
        String sql = "SELECT ID_CRIPT, NOME, SIGLA, VALOR_ATUAL FROM CRIPTOMOEDA ORDER BY ID_CRIPT";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n=== Lista de Criptomoedas ===");

            boolean encontrou = false;
            while (rs.next()) {
                encontrou = true;
                int id = rs.getInt("ID_CRIPT");
                String nome = rs.getString("NOME");
                String sigla = rs.getString("SIGLA");
                double valor = rs.getDouble("VALOR_ATUAL");

                System.out.printf("ID: %d | Nome: %-15s | Sigla: %-5s | Valor Atual: R$ %.2f%n",
                        id, nome, sigla, valor);
            }

            if (!encontrou) {
                System.out.println("Nenhuma criptomoeda cadastrada.");
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar criptomoedas: " + e.getMessage());
        }
    }

}