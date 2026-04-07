import java.util.Scanner;

public class NotasAlunos {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);

        double nota1, nota2, media;
        int aprovados = 0, exame = 0, reprovados = 0;
        double somaMedias = 0;

        for (int i = 1; i <= 6; i++) {
            System.out.println("\nAluno " + i);

            System.out.print("Digite a primeira nota: ");
            nota1 = Sc.nextDouble();

            System.out.print("Digite a segunda nota: ");
            nota2 = Sc.nextDouble();

            media = (nota1 + nota2) / 2;
            somaMedias += media;

            System.out.println("Média: " + media);

            if (media <= 3) {
                System.out.println("Situação: REPROVADO");
                reprovados++;
            } else if (media < 7) {
                System.out.println("Situação: EXAME");
                exame++;
            } else {
                System.out.println("Situação: APROVADO");
                aprovados++;
            }
        }

        double mediaClasse = somaMedias / 6;

        System.out.println("\n=== RESULTADO FINAL ===");
        System.out.println("Total de aprovados: " + aprovados);
        System.out.println("Total de alunos em exame: " + exame);
        System.out.println("Total de reprovados: " + reprovados);
        System.out.println("Média da classe: " + mediaClasse);

        Sc.close();
    }
}
