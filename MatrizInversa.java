import java.io.File;
import java.util.Scanner;

public class MatrizInversa {

    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(new File("entrada.txt"));
            int n = sc.nextInt();
            if (n != 2) {
                System.out.println("Este código solo funciona para matrices 2x2");
                return;
            }

            double a = sc.nextDouble();
            double b = sc.nextDouble();
            double c = sc.nextDouble();
            double d = sc.nextDouble();

            double det = a*d - b*c;
            if (det == 0) {
                System.out.println("La matriz no tiene inversa (determinante cero)");
                return;
            }

            double[][] inversa = {
                { d/det, -b/det },
                { -c/det, a/det }
            };

            System.out.println("Matriz inversa:");
            for (int i=0; i<2; i++) {
                for (int j=0; j<2; j++) {
                    System.out.printf("%8.3f ", inversa[i][j]);
                }
                System.out.println();
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


