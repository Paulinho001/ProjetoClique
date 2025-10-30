package controller;

import model.ContadorModelo;
import view.ContadorVisao;

public class ContadorControlador {
    private ContadorModelo modelo;
    private ContadorVisao visao;

    public ContadorControlador(ContadorModelo modelo, ContadorVisao visao) {
        this.modelo = modelo;
        this.visao = visao;

        visao.addAcaoClique(e -> {
            modelo.incrementar();
            visao.atualizarContador(modelo.getContador());
        });

        visao.addAcaoResetar(e -> {
            modelo.resetar();
            visao.atualizarContador(modelo.getContador());
        });
    }

    public void iniciar() {
        visao.setVisible(true);
    }
}
