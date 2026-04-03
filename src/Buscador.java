import modelo.Endereco;

public class Buscador {
    public static void main(String[] args) {
        ConsultaCep consultaCep = new ConsultaCep();
        Endereco endereco = consultaCep.buscaEndereco("");
        System.out.println(endereco);
    }
}