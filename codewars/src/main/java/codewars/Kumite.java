package codewars;

import java.util.Arrays;

public class Kumite {
    public static boolean block(int[] attackers, int[] defenders) {
        int atacantesVivos = 0;
        int defensoresVivos = 0;

        for (int i = 0; i < attackers.length && i < defenders.length; i++) {
            if (attackers[i] > defenders[i]) {
                atacantesVivos++;
            } else if (defenders[i] > attackers[i]) {
                defensoresVivos++;
            }
        }

        if (attackers.length > defenders.length) {
            atacantesVivos += attackers.length - defenders.length;
        } else if (defenders.length > attackers.length) {
            defensoresVivos += defenders.length - attackers.length;
        }

        if (defensoresVivos > atacantesVivos) {
            return true;
        } else if (atacantesVivos > defensoresVivos) {
            return false;
        } else {
            int totalInicialDefensores = Arrays.stream(defenders).sum();
            int totalInicialAtacantes = Arrays.stream(attackers).sum();

            return totalInicialDefensores >= totalInicialAtacantes;
        }
    }
}