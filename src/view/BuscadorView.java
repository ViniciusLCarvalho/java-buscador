package view;

import java.util.Scanner;

import model.Endereco;

public class BuscadorView {
    public String solicitarCep() {
        try (Scanner leitura = new Scanner(System.in)) {
            System.out.println("Digite um numero de CEP para consulta:");
            return leitura.nextLine();
        }
    }

    public void exibirEndereco(Endereco endereco) {
        System.out.println(endereco);
    }

    public void exibirSucessoArquivo(String cep) {
        System.out.println("Arquivo " + cep + ".json gerado com sucesso.");
    }

    public void exibirErro(String mensagem) {
        System.out.println(mensagem);
        System.out.println("Finalizando a aplicacao");
    }
}
