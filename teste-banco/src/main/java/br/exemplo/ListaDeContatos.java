package br.exemplo;
import java.util.Scanner;

public class ListaDeContatos {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        int opcao = 0;
        boolean on = true;




        do {

            System.out.println("Lista De contatos");

            System.out.println("1 - Adicionar um contato");
            System.out.println("2 - Ver Contatos");
            System.out.println("3 - Remover");
            System.out.println("5 - Sair");

            System.out.println("Selecione a opçao desejada: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Adicionar um contato");
                    break;
                case 2:

            System.out.println("Ver lista de contatos");
            break;

            case 3: 
            System.out.println("Remover um contato");
            break;
                
            case 5:

            System.out.println("Encerrando");
            on = false;
            break;
            default:

                System.out.println("Opçao invalida");
                    break;
            }


        }while(on);
    }
    
}
