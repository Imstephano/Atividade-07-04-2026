public class QuadradosdosNumero {
    public static void main(String[] args) {
        
        System.out.println("Quadrados dos números inteiros de 15 a 100:\n");
        
        for (int i = 15; i <= 100; i++) {
            int quadrado = i * i;
            System.out.println("O quadrado de " + i + " é " + quadrado);
        }
    }
}