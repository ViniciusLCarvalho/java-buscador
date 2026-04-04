
package controller;

import java.io.IOException;

import model.ConsultaCep;
import model.Endereco;
import model.GeradorDeArquivo;
import view.BuscadorView;

public class BuscadorController {
    private final BuscadorView view;
    private final ConsultaCep consultaCep;
    private final GeradorDeArquivo geradorDeArquivo;

    public BuscadorController() {
        this.view = new BuscadorView();
        this.consultaCep = new ConsultaCep();
        this.geradorDeArquivo = new GeradorDeArquivo();
    }

    public void iniciar() {
        String cep = view.solicitarCep();

        try {
            Endereco endereco = consultaCep.buscaEndereco(cep);
            view.exibirEndereco(endereco);
            geradorDeArquivo.salvaJson(endereco);
            view.exibirSucessoArquivo(endereco.cep());
        } catch (RuntimeException | IOException e) {
            view.exibirErro(e.getMessage());
        }
    }
}
