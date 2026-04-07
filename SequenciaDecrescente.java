public class SequenciaDecrescente {
    public static void main(String[] args) {
        
        System.out.println("Sequência de 100 até 1:");
        
        for (int i = 100; i >= 1; i--) {
            System.out.print(i);
            
            if (i > 1) {
                System.out.print(", ");
            }
        }
        
        System.out.println(".");  // ponto final no final da sequência
    }
}