import java.util.Scanner;

public class metodo02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a,b,c;

        System.out.println("Insira o valor do a");
        a=sc.nextInt();
        System.out.println("Insira o valor do b");
        b=sc.nextInt();
        System.out.println("Insira o valor do c");
        c=sc.nextInt();

        if (validar(a,b,c)) {
            classificar(a,b,c);

        }
        else {
            System.out.println("Os valores não formam um triangulo");
        }
    }

    public static boolean validar(double a, double b, double c){
        return (a<b + c && b<a+c && c<a+b);
    }

    public static void classificar(double a, double b, double c){
        if (a==b && b==c){
            System.out.println("Triangulo equilatro");
        }
        else if (a == b || a == c || b==c){
            System.out.println("Triangulo isósceles");
        }
        else {
            System.out.println("Triangulp escaleno");
        }
    }
}
