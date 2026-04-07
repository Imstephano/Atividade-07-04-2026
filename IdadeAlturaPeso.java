import java.util.Scanner;

public class IdadeAlturaPeso {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);

        int idade;
        double altura, peso;

        int maiores50 = 0;
        int cont1020 = 0;
        double somaAlturas = 0;
        int pesoMenor40 = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.println("\nPessoa " + i);

            System.out.print("Digite a idade: ");
            idade = Sc.nextInt();

            System.out.print("Digite a altura (em metros): ");
            altura = Sc.nextDouble();

            System.out.print("Digite o peso (em kg): ");
            peso = Sc.nextDouble();

            // a) Pessoas com mais de 50 anos
            if (idade > 50) {
                maiores50++;
            }

            // b) Média das alturas entre 10 e 20 anos
            if (idade >= 10 && idade <= 20) {
                somaAlturas += altura;
                cont1020++;
            }

            // c) Pessoas com peso inferior a 40 kg
            if (peso < 40) {
                pesoMenor40++;
            }
        }

        // Cálculo da média das alturas (10 a 20 anos)
        double mediaAltura = 0;
        if (cont1020 > 0) {
            mediaAltura = somaAlturas / cont1020;
        }

        // Cálculo da porcentagem
        double percentualPesoMenor40 = (pesoMenor40 * 100.0) / 10;

        System.out.println("\n=== RESULTADOS ===");
        System.out.println("Quantidade de pessoas com mais de 50 anos: " + maiores50);
        System.out.println("Média das alturas (idade entre 10 e 20 anos): " + mediaAltura);
        System.out.println("Porcentagem de pessoas com peso inferior a 40 kg: " 
                           + percentualPesoMenor40 + "%");

        Sc.close();
    }
}