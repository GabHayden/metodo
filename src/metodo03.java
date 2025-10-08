import java.util.Scanner;

public class metodo03 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int x,y,z, maior;

        System.out.println("primeiro valor --> ");
        x=sc.nextInt();

        System.out.println("segundo valor --> ");
        y=sc.nextInt();

        System.out.println("terceiro valor --> ");
        z=sc.nextInt();

        maior = calcularmaior(x,y,z);

        System.out.println(maior);
    }

    public static int calcularmaior(int x, int y, int z){
        if (x>y && x>z){
            //retorno de valor
            return x;
        }
        else if (y>z){
            return y;
        }
        return z;
    }
}
