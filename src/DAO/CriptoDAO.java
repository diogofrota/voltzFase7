package DAO;

import ConectDb.ConnectionFactory;
import model.Aplicacao;
import model.Criptomoeda;
import model.Usuario;
import Validador.Validador;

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

        // ====== VALIDAÇÕES ======

        if (!Validador.validarNomeCripto(nome)) {
            System.out.println("❌ Nome inválido! Digite pelo menos 2 caracteres.");
            return;
        }

        if (!Validador.validarSigla(sigla)) {
            System.out.println("❌ Sigla inválida! Deve ter exatamente 3 letras. Ex: BTC");
            return;
        }

        if (!Validador.validarValor(valor)) {
            System.out.println("❌ Valor inválido! O preço deve ser maior que zero.");
            return;
        }

        // ====== SE PASSOU, SALVA NO BANCO ======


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

        List<Criptomoeda> lista = new ArrayList<>();

        String sql = "SELECT NOME, SIGLA, VALOR_ATUAL FROM CRIPTOMOEDA ORDER BY ID_CRIPT";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n=== Lista de Criptomoedas ===");

            while (rs.next()) {

                Criptomoeda c = new Criptomoeda(
                        rs.getString("NOME"),
                        rs.getString("SIGLA"),
                        rs.getDouble("VALOR_ATUAL")
                );

                lista.add(c);
            }

            if (lista.isEmpty()) {
                System.out.println("Nenhuma criptomoeda cadastrada.");
                return;
            }

            // EXIBE A LISTA
            for (Criptomoeda c : lista) {
                System.out.printf(
                        "Nome: %-15s | Sigla: %-5s | Valor Atual: R$ %.2f%n",
                         c.getNome(), c.getSigla(), c.getValorAtual()
                );
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar criptomoedas: " + e.getMessage());
        }
    }


    public static void buscarCriptomoedaPorSigla() {

        System.out.print("Digite a sigla da criptomoeda: ");
        String sigla = scanner.nextLine().toUpperCase(); // padroniza

        String sql = "SELECT NOME, SIGLA, VALOR_ATUAL FROM CRIPTOMOEDA WHERE SIGLA = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, sigla);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Criptomoeda c = new Criptomoeda(
                            rs.getString("NOME"),
                            rs.getString("SIGLA"),
                            rs.getDouble("VALOR_ATUAL")
                    );

                    System.out.println("\n=== CRIPTOMOEDA ENCONTRADA ===");
                    System.out.println("Nome:        " + c.getNome());
                    System.out.println("Sigla:       " + c.getSigla());
                    System.out.println("Valor Atual: R$ " + c.getValorAtual());
                    System.out.println("================================\n");

                } else {
                    System.out.println("\n❌ Nenhuma criptomoeda encontrada com a sigla: " + sigla + "\n");
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar criptomoeda: " + e.getMessage());
        }
    }



}