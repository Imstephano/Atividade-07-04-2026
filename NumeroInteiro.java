import java.util.Scanner;

    public class NumeroInteiro{

        public static void main(String[] args){

            Scanner Sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int num = Sc.nextInt();

        System.out.print("Sequência: ");
        for (int i = 1; i <= num; i++) {
            System.out.print(i + " ");
        }

        Sc.close();

        }
    }