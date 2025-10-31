package ind.Principal;

import ind.Matrix_numero.MatrixNumerica;

public class Principal4 {

        public static void main(String[] args) {

            int[][] numeros = {
                    {8, 2, 3},
                    {4, 9, 6},
                    {7, 5, 10}
            };

            MatrixNumerica matriz = new MatrixNumerica("Matriz de Teste", numeros);

            matriz.imprimirMatriz();

            System.out.println();


            int valorMinimo = 5;
            boolean resultado = matriz.verificarDiagonal(valorMinimo);


            if (resultado) {
                System.out.println(" Todos os valores da diagonal principal são maiores que " + valorMinimo + ".");
            } else {
                System.out.println(" Nem todos os valores da diagonal principal são maiores que " + valorMinimo + ".");
            }
        }
    }


