/**
 * @author Thales Monteiro
 * @since 2026
 */
import javax.swing.*;

public class Contador {
    public static void main(String[] args){
        //troquei o scanner pela entrada de dados pelo swing.
        int parametroUm = Integer.parseInt(JOptionPane.showInputDialog("Digite o primeiro parâmetro "));
        int parametroDois = Integer.parseInt(JOptionPane.showInputDialog("Digite o segundo parâmetro "));
        try {
            //chamando o método contendo a lógica de contagem
            contar(parametroUm, parametroDois);
        }catch (ParametrosInvalidosException exception){
            //imprimir a mensagem: O segundo parâmetro deve ser maior que o primeiro
            System.out.println(exception.getMessage());
        }
    }

    public static void contar(int parametroUm, int parametroDois) throws ParametrosInvalidosException {
        //validar se parametroUm é MAIOR que parametroDois e lançar a exceção
        if (parametroUm > parametroDois){
            throw new ParametrosInvalidosException("O segundo parâmetro deve ser maior que o primeiro");
        }
        int contagem = parametroDois -  parametroUm;
        for(int i = 1; i <= contagem; i++){
            System.out.println("Imprimindo o número " + i);


        }

    }
}
