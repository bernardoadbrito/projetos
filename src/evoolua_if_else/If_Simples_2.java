/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package evoolua_if_else;

/**
 *
 * @author Usuario
 */
public class If_Simples_2 {

    public static void main(String[] args) {

        /* Victor abre Auto Escola -> TeteuAuto Escola
           
        Regra do seu negocio - condicao para CNH
           Se a pessoa tiver  18 anos ou mais -> pode tirar CNH
           Se tiver menos que 18 anos -> não pode tirar CNH
           
         */
 /* estrutura Padrao do IF
        if (condição for verdadeira {
             Faz tal coisa
        }
         */
        String nome = "Farukão com ÃO"; // nome da Pessoa que vai na AutoEscola Teteu
        int idadePessoa = 15; // idade da pessoa
        int idadeMinima = 18; // idade minima para tirar CNH

        /* 01 - Se a Pessoa que chegar na AutoEscola tiver 18 anos ou mais */
        if (idadePessoa >= idadeMinima) {
            System.out.println("pode tirar CNH " + nome);
        }

        /* 03 - Se a Pessoa que chegar na AutoEscola tiver menos que 18 anos*/
        if (idadePessoa < idadeMinima) {
            System.out.println("nao pode tirar CNH " + nome);
        }
        
        

    }

}
