package org.example.exercicio1;


import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Exercicio1 {

    private static void resolveSubConjunto(int i, int[] conjunto, List<List<Integer>> resultado, List<Integer> subConjunto) {

        if (conjunto.length == i) {
            resultado.add(new ArrayList<>(subConjunto));
            return;
        }

        subConjunto.add(conjunto[i]);
        resolveSubConjunto(i + 1, conjunto, resultado, subConjunto);

        subConjunto.remove(subConjunto.size() -1);
        resolveSubConjunto(i + 1, conjunto, resultado, subConjunto);
    }

    public static List<List<Integer>> subConjuntos(int[] conjunto, int n) {
        List<List<Integer>> resultado = new ArrayList<>();
        List<Integer> subConjunto = new ArrayList<>();

        resolveSubConjunto(0, conjunto, resultado, subConjunto);


        return resultado
                .stream()
                .filter((elemento) -> elemento.size() == n)
                .collect(Collectors.toList());



    }

}
