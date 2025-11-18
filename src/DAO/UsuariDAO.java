package DAO;


import ConectDb.ConnectionFactory;
import model.Aplicacao;
import model.Criptomoeda;
import model.Usuario;
import Validador.Validador;


import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

public class UsuariDAO {

    static List<Usuario> usuarios = new ArrayList<>();
    static List<Aplicacao> aplicacoes = new ArrayList<>();
    static List<Criptomoeda> criptomoedas = new ArrayList<>();
    static Map<Usuario, List<Aplicacao>> historicoAplicacoes = new HashMap<>();
    static Map<Criptomoeda, Double> cotacoes = new HashMap<>();
    static Scanner scanner = new Scanner(System.in);





    public static void cadastrarUsuario() {

        System.out.print("Usurário - Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Usuário - CPF  ");
        String cpf = scanner.nextLine();

        System.out.print("Usuário - Telefone  ");
        String tel = scanner.nextLine();

        System.out.print("Usuário - E-mail  ");
        String email = scanner.nextLine();

        System.out.print("Usuário - Senha  ");
        String senha = scanner.nextLine();

        // ======= VALIDAÇÕES =======
        if (!Validador.validarNome(nome)) {
            System.out.println("❌ Nome inválido!");
            return;
        }

        if (!Validador.validarCPF(cpf)) {
            System.out.println("❌ CPF inválido! Deve ter 11 dígitos.");
            return;
        }

        if (!Validador.validarTelefone(tel)) {
            System.out.println("❌ Telefone inválido!");
            return;
        }

        if (!Validador.validarEmail(email)) {
            System.out.println("❌ E-mail inválido!");
            return;
        }

        if (!Validador.validarSenha(senha)) {
            System.out.println("❌ Senha muito curta!");
            return;
        }


        // --- ABRE CONEXÃO AQUI ---
        try (Connection conn = ConnectionFactory.getConnection()) {
            // Se quiser apenas testar:
            System.out.println("Conectado ao Oracle!");

            // Se já quiser persistir no BD:
            String sql = "INSERT INTO USUARIO (NOME, CPF, TELEFONE, EMAIL, SENHA) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, nome);
                ps.setString(2, cpf);
                ps.setString(3, tel);
                ps.setString(4, email);
                ps.setString(5, senha);
                int linhas = ps.executeUpdate();
                System.out.println(linhas + " registro(s) inserido(s) no banco.");
            }
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar no banco: " + e.getMessage());
        }

        System.out.println("Usuario cadastrado com sucesso!");
    }


    public static List<Usuario> listarUsuarios() {

        List<Usuario> lista = new ArrayList<>();

        String sql = "SELECT NOME, CPF, TELEFONE, EMAIL, SENHA FROM USUARIO ORDER BY ID_USUARIO";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Usuario u = new Usuario(
                        rs.getString("NOME"),
                        rs.getString("CPF"),
                        rs.getString("TELEFONE"),
                        rs.getString("EMAIL"),
                        rs.getString("SENHA")
                );
                lista.add(u);
            }

            System.out.println("\n=== Lista de Usuarios ===");

            if (lista.isEmpty()) {
                System.out.println("Nenhum usuário encontrado!");
            } else {
                for (Usuario u : lista) {
                    System.out.printf(
                            "ID: %d | Nome: %s | CPF: %s | Telefone: %s  | E-mail : %s \n",
                            u.getId(), u.getNome(), u.getCpf(), u.getTelefone(), u.getEmail()
                    );
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar usuários: " + e.getMessage());
        }

        return lista;
    }



    public static void atualizarTelefoneUsuario() {
        System.out.print("Usuario - Nome: ");
        String nome = scanner.nextLine().trim();

        System.out.print("Usuário - Novo telefone: ");
        String novotel = scanner.nextLine().trim();
//        scanner.nextLine(); // consome o \n

        String sql = "UPDATE USUARIO " +
                     "SET TELEFONE = ? " +
                     "WHERE UPPER(TRIM(NOME)) = UPPER(?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, novotel);
            ps.setString(2, nome);

            int linhas = ps.executeUpdate();

            if (linhas == 0) {
                System.out.println("Não encontrei esse registro: " + nome);
            } else {
                System.out.println("Telefone atulizado com suscesso "  + nome + "e" + novotel);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar preço: " + e.getMessage());
        }
    }




    public static void excluirUsuario(){
        System.out.print("Usuario - excluir: ");
        String nome = scanner.nextLine();

        String sql = "DELETE FROM USUARIO WHERE UPPER(NOME) = UPPER(?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nome);

            int linhas = ps.executeUpdate();

            if (linhas == 0) {
                System.out.println("Nenhuma usuário encontrado com o nome: " + nome);
            } else {
                System.out.println("Usuario " + nome + " excluída com sucesso!");
            }

        } catch (SQLException e) {
            System.err.println("Erro ao excluir criptomoeda: " + e.getMessage());
        }

    }

    //----------- busca pelo CPF exibe apenas um registro---------------//

    public static void buscarUsuarioPorCPF() {

        System.out.print("Digite o CPF do usuário: ");
        String cpf = scanner.nextLine();

        String sql = "SELECT ID_USUARIO, NOME, CPF, TELEFONE, EMAIL, SENHA FROM USUARIO WHERE CPF = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, cpf);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    System.out.println("\n===== USUÁRIO ENCONTRADO =====");
                    System.out.println("ID:        " + rs.getInt("ID_USUARIO"));
                    System.out.println("Nome:      " + rs.getString("NOME"));
                    System.out.println("CPF:       " + rs.getString("CPF"));
                    System.out.println("Telefone:  " + rs.getString("TELEFONE"));
                    System.out.println("E-mail:    " + rs.getString("EMAIL"));
                    System.out.println("Senha:     " + rs.getString("SENHA"));
                    System.out.println("==============================\n");
                } else {
                    System.out.println("❌ Nenhum usuário encontrado com esse CPF!");
                }

            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar usuário: " + e.getMessage());
        }
    }







}
