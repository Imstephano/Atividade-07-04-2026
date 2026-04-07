/* EXERCÍCIO 7 ELEIÇÃO PRESIDENCIAL */

import java.util.Scanner;

public class EleiçãoPresidencial {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);

        int candidato1 = 0;
        int candidato2 = 0;
        int candidato3 = 0;
        int candidato4 = 0;
        int nulos = 0;
        int brancos = 0;

        int voto;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Eleitor " + i + " - Digite seu voto: ");
            voto = Sc.nextInt();

            switch (voto) {
                case 1:
                    candidato1++;
                    break;
                case 2:
                    candidato2++;
                    break;
                case 3:
                    candidato3++;
                    break;
                case 4:
                    candidato4++;
                    break;
                case 5:
                    nulos++;
                    break;
                case 6:
                    brancos++;
                    break;
                default:
                    System.out.println("Voto inválido!");
                    i--; // repete o eleitor
                    break;
            }
        }

        int totalVotos = 10;
        int totalBrancosENulos = brancos + nulos;
        double percentualBrancosENulos = (totalBrancosENulos * 100.0) / totalVotos;

        System.out.println("\n=== RESULTADO DA ELEIÇÃO ===");
        System.out.println("Candidato 1: " + candidato1 + " votos");
        System.out.println("Candidato 2: " + candidato2 + " votos");
        System.out.println("Candidato 3: " + candidato3 + " votos");
        System.out.println("Candidato 4: " + candidato4 + " votos");
        System.out.println("Votos nulos: " + nulos);
        System.out.println("Votos em branco: " + brancos);
        System.out.println("Percentual de votos brancos e nulos: " 
                           + percentualBrancosENulos + "%");

        Sc.close();
    }
}