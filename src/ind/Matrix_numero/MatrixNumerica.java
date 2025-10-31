package ind.Matrix_numero;

public class MatrixNumerica {
        private String nomeMatriz;
        private int[][] matrizNumeros;


        public MatrixNumerica() {
            this.nomeMatriz = "Matriz Desconhecida";
            this.matrizNumeros = new int[3][3];
        }


        public MatrixNumerica(String nomeMatriz, int[][] matrizNumeros) {
            this.nomeMatriz = nomeMatriz;
            this.matrizNumeros = matrizNumeros;
        }


        public void imprimirMatriz() {
            System.out.println("Nome da matriz: " + nomeMatriz);
            System.out.println("Valores da matriz:");

            for (int i = 0; i < matrizNumeros.length; i++) {
                for (int j = 0; j < matrizNumeros[i].length; j++) {
                    System.out.print(matrizNumeros[i][j] + "\t");
                }
                System.out.println();

            }
        }


        public boolean verificarDiagonal(int valorMinimo) {
            for (int i = 0; i < matrizNumeros.length; i++) {

                if (matrizNumeros[i][i] <= valorMinimo) {
                    return false;
                }
            }
            return true;
        }
    }


