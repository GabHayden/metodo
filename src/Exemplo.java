import java.util.Random;

public class Exemplo {
    public static void main(String[] args) {
        int[]vetor= new int[10];

        preencher(vetor);
        imprimir(vetor);
    }
    public static void preencher(int[] vetor){
        Random random=new Random();
        for (int i=0; i<vetor.length;i++){
            vetor[i] = random.nextInt(2,10);
            }
    }
    public static void imprimir(int[] vetor){
        for (int valor: vetor){
            System.out.println(valor + " ");
        }
    }
    public static int somar(int[]vetor){
        int total =0;
        for (int valor:vetor){
            total+=valor;
        }
        return total;
    }

    public static double calcularmedia(int[] vetor){
        return somar(vetor)/vetor.length;
    }
    public static int maiorvalor(int[]vetor){
        int maior= Integer.MIN_VALUE;
        for (int valor:vetor){
            if (valor>maior){
                maior=valor;
            }
        }
        return maior;
    }
}



