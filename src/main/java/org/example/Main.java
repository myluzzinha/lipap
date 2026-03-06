package org.example;

import javax.swing.*;

import java.awt.*;

import java.awt.event.ActionEvent; //Import para o evento do botão

import java.awt.event.ActionListener;

public class Main {
    public static void main(String[] args) {



        //1. Configuração do JFrame
        JFrame janela = new JFrame("Logística Express - Confirmação");
        janela.setSize(450, 350);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);
        janela.setLayout(new BorderLayout());

        // 2. Cabeçalho (Título)
        JPanel painelTitulo = new JPanel();
        painelTitulo.setBackground(new Color(41, 128, 185));
        JLabel labelTitulo = new JLabel( "CONTROLE DE ENTRADA");
        labelTitulo.setForeground(Color.WHITE);
        labelTitulo.setFont(new Font("Arial", Font.BOLD,  18));
        painelTitulo.add(labelTitulo);

        // 3. Corpo (Informações)
        JPanel painelCorpo = new JPanel();
        painelCorpo.setLayout(new GridLayout(4, 1, 10, 10));
        // Aumentei para 4 linhas
        painelCorpo.setBorder(BorderFactory.createEmptyBorder( 20,  20,  20,  20));

        JLabel labelMotorista = new JLabel("Motorista: João Silva");
        JLabel labelPlaca = new JLabel("Placa: ABC-1234");
        JLabel labelStatus = new JLabel("Status: Aguardando Confirmação...");

        JButton botaoConfirmar = new JButton("Confirmar Check-in");
        botaoConfirmar.setBackground(new Color(46, 204,113)); // Verde para "Sucesso"
        botaoConfirmar.setForeground(Color.BLACK);

        // AÇÃO DO BOTÃO: Aqui a magica acontece
        botaoConfirmar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //JOptionPane: Exibe a caixinha de diálogo simples
                JOptionPane.showMessageDialog(janela, "Check-in realizado com sucesso!" +
                        "\nCarga liberada para o pátio.");

            }
        });

        // Adicionando tudo ao painel do corpo
        painelCorpo.add(labelMotorista);
        painelCorpo.add(labelPlaca);
        painelCorpo.add(labelStatus);
        painelCorpo.add(botaoConfirmar);

        // Montagem final
        janela.add(painelTitulo, BorderLayout.NORTH);
        janela.add(painelCorpo, BorderLayout.CENTER);

        janela.setVisible(true);


    }

    {

    }
}