package CriandoFilaDeConsultaMedica;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class ConsultaMedica {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Queue<String> fila = new LinkedList<>();


        int opcao;

        do {
            System.out.println("\n1 - Cadastrar paciente");
            System.out.println("2 - Chamar proximo");
            System.out.println("3 - Mostrar fila");
            System.out.println("4 - Sair");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

            case 1:
                System.out.println("Digite o nome do paciente: ");
                String nome = scanner.nextLine();

                fila.add(nome);

                System.out.println(nome + "entrou na fila");
                break;

                case 2:
                    if(fila.isEmpty()) {
                        System.out.println("Não há pacientes na fila");
                    } else  {
                        String atendimento = fila.poll();
                        System.out.println("Paciente atendido: " + atendimento);
                    }
                    break;

                    case 3:
                        System.out.println("Fila atual: " + fila);
                        break;

            }
        } while (opcao != 0);

        scanner.close();

    }


}
