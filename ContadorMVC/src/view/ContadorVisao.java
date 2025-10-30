package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class ContadorVisao extends JFrame {
    private JLabel lblContador;
    private JButton btnClique;
    private JButton btnResetar;

    public ContadorVisao() {
        setTitle("Contador de Cliques (MVC)");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        lblContador = new JLabel("Cliques: 0", SwingConstants.CENTER);
        lblContador.setFont(new Font("Arial", Font.BOLD, 18));

        btnClique = new JButton("Clique");
        btnResetar = new JButton("Resetar");

        JPanel painel = new JPanel();
        painel.add(btnClique);
        painel.add(btnResetar);

        add(lblContador, BorderLayout.CENTER);
        add(painel, BorderLayout.SOUTH);
    }

    public void atualizarContador(int valor) {
        lblContador.setText("Cliques: " + valor);
    }

   
    public void addAcaoClique(ActionListener listener) {
        btnClique.addActionListener(listener);
    }

    public void addAcaoResetar(ActionListener listener) {
        btnResetar.addActionListener(listener);
    }
}
