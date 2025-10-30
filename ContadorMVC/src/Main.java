import model.ContadorModelo;
import view.ContadorVisao;
import controller.ContadorControlador;

public class Main {
    public static void main(String[] args) {
        ContadorModelo modelo = new ContadorModelo();
        ContadorVisao visao = new ContadorVisao();
        ContadorControlador controlador = new ContadorControlador(modelo, visao);

        controlador.iniciar();
    }
}
