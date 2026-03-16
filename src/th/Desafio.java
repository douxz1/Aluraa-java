package th;

import java.util.Random;
import java.util.Scanner;

public class Desafio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();
        int numeroSecreto = rand.nextInt(101);  // 0 a 100
        int tentativas = 0;

        System.out.println("Adivinhe o número de 0 a 100! Você tem 5 tentativas.");

        while (tentativas < 5) {
            System.out.print("Tentativa " + (tentativas + 1) + ": ");
            int chute = scanner.nextInt();
            tentativas++;

            if (chute == numeroSecreto) {
                System.out.println("Parabéns, ! Acertou em " + tentativas + " tentativas!");
                break;
            } else if (chute > numeroSecreto) {
                System.out.println("Seu chute é MAIOR!");
            } else {
                System.out.println("Seu chute é MENOR!");
            }
        }

        if (tentativas == 5) {
            System.out.println("Perdeu, playboy! O número era " + numeroSecreto + ".");
        }

        scanner.close();
    }
}
