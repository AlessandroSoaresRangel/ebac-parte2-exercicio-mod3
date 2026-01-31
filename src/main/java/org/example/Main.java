package org.example;

import org.example.exercicio1.Exercicio1;
import org.example.exercicio2.Exercicio2;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // exercicio 1
        System.out.println("Exercicio 1");
        System.out.println();

        List<List<Integer>> resultado = Exercicio1.subConjuntos(new int[]{1,2,3}, 2);

        for(List<Integer> subConjunto : resultado) {
            System.out.print("[");
            for(int i = 0; i < subConjunto.size(); i ++) {
                System.out.print(subConjunto.get(i));
                if(i != subConjunto.size() - 1) System.out.print(", ");
            }

            System.out.print("]");
        }

        //exercicio 2

        System.out.println();
        System.out.println();
        System.out.println("Exercicio 2");
        System.out.println();


        Exercicio2 exercicio2 = new Exercicio2();

        List<Integer> moedas = exercicio2.troco(18);

        int moedasDe5 = 0;
        int moedasDe2 = 0;
        int moedasDe1 = 0;

        for (int moeda : moedas) {
            if (moeda == 5) {
                moedasDe5 += 1;
            }else if (moeda == 2) {
                moedasDe2 += 1;
            } else {
                moedasDe1 += 1;
            }
        }

        System.out.println(moedasDe5 + " Moedas de 5, " + moedasDe2 +" Moedas de 2, " + moedasDe1 + " Moedas de 1");
    }
}