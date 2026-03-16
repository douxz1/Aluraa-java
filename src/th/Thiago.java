package th;

import java.util.Scanner;

//Jesus was here
public class Thiago {
    public static void main(String[] args) {
        Scanner sc1 = new Scanner(System.in);
        double mediaAvaliacao = 0;
        double nota = 0;


        for (int i = 0; i < 2 ; i++) {
            System.out.println("Digite sua avaliação para meu desempenho: ");
            nota = sc1.nextDouble();
            mediaAvaliacao += nota;

        }
        System.out.println("Media de avaliaçães: " +mediaAvaliacao/2);
    }


}
