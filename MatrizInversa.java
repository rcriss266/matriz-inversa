public class MatrizInversa {

    public static void main(String[] args) {

     
        double[][] A = {
            {2, 1},
            {5, 3}
        };

        
        double det = (A[0][0] * A[1][1]) - (A[0][1] * A[1][0]);

        if (det == 0) {
            System.out.println("La matriz no tiene inversa ");
            return;
        }

        
        double[][] inv = new double[2][2];

        inv[0][0] =  A[1][1] / det;
        inv[0][1] = -A[0][1] / det;
        inv[1][0] = -A[1][0] / det;
        inv[1][1] =  A[0][0] / det;

        
        System.out.println("La matriz inversa es:");

        for (int i = 0; i < 2; i++) {
            System.out.print("[ ");
            for (int j = 0; j < 2; j++) {
                System.out.print(inv[i][j] + " ");
            }
            System.out.println("]");
        }
    }
}
