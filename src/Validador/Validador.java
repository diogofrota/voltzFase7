package Validador;

public class Validador {

   // ----------------- Função de Validar cadastro do usurário----------------//

    public static boolean validarNome(String nome) {
        return nome != null && nome.length() >= 2;
    }

    public static boolean validarCPF(String cpf) {
        return cpf != null && cpf.length() == 11;
        // validação simples! só checa tamanho
    }

    public static boolean validarTelefone(String telefone) {
        return telefone != null && telefone.length() >= 8;
    }

    public static boolean validarEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }

    public static boolean validarSenha(String senha) {
        return senha != null && senha.length() >= 4;
    }


    //---------------- Valida o cadastro das criptomedas ---------------------///

    public static boolean validarNomeCripto(String nome) {
        return nome != null && nome.length() >= 2;
    }

    public static boolean validarSigla(String sigla) {
        return sigla != null
                && sigla.length() == 3
                && sigla.matches("[A-Za-z]{3}");
        // permite só letras (ex: BTC, ETH)
    }

    public static boolean validarValor(double valor) {
        return valor > 0;  // preço deve ser positivo
    }




}
