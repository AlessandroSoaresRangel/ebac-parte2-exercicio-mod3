package org.example.exercicio2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Exercicio2 {

    private int[] moedas;

    public Exercicio2 () {
        moedas = new int[] {
                5, 2, 1
        };
    }

    public List<Integer> troco(int valor) {
        Arrays.sort(moedas);
        List<Integer> resultado = new ArrayList<>();
        int trocado = 0;

        for (int i = moedas.length - 1; i > -1; i--) {

            while (trocado < valor && trocado + moedas[i] <= valor) {
                trocado += moedas[i];
                resultado.add(moedas[i]);
            }

        }

        return resultado;

    }
}
