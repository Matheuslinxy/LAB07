package ind.Principal;

import ind.Estoque_loja.EstoqueLoja;

public class Principal2 {

    public static void main(String[] args) {

        int[][] lotes = {
                {100, 30},
                {80, 90},
                {120, 50},
                {60, 20}
        };

        EstoqueLoja estoque = new EstoqueLoja("Camisa Atlaz", lotes);
        estoque.imprimirEstoque();
        System.out.println();
        int limite = 70;
        boolean critico = estoque.verificarLoteCritico(limite);

        if (critico) {
            System.out.println("Existe lote com vendas acima de " + limite + " unidades!");
        } else {
            System.out.println("Nenhum lote ultrapassou o limite de " + limite + " unidades.");
        }

    }
}


