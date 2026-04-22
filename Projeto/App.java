package Projeto;

import javax.swing.JButton;
import javax.swing.JFrame; //biblioteca utilizada
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class App {
    public static void main(String[] args){
        
        //Criar 
        JFrame janela = new JFrame(); 
        JButton botao = new JButton("clique aqui");

        //Adicionar
        janela.add(botao);

        //configurar
        botao.setBounds(0, 0, 100, 30); //posição x, posição y, largura, altura
        botao.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Botão clicado!");
            }
        });

        janela.setLayout(null);
        //Configurar janela
        janela.setBounds(600, 150, 400, 400); // posição x, posição y, largura, altura
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // fechar programa quando apertar "X"
        janela.setVisible(true); //trata da visibilidade da janela
    }
}
