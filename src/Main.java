import java.util.Random;

public class Main{

    // Byter verdier på posisjon i og posisjon j
    public static void bytt(int[] tab, int i, int j){
        int tmp = tab[i];
        tab[i] = tab[j];
        tab[j] = tmp;
    }

    public static int finnMinstePosisjon(int[] tab, int start){
        int mp = start;
        for (int i = start + 1; i < tab.length; i++){
            if (tab[i] < tab[mp]){
                mp = i;
            }
        }

        return mp;
    }

    public static void plukkSortering(int[] a){
        for (int i = 0; i < a.length; i++){
            int mp = finnMinstePosisjon(a, i);
            bytt(a, mp, i);
        }
    }

    public static void vis(int[] t){
        for (int e : t){
            System.out.print(e + " ");
        }

        System.out.println();
    }

    public static boolean erSortert(int[] a){
        for (int i = 0; i < a.length - 1; i++){
            if (a[i] > a[i+1]){
                return false;
            }
        }

        return true;
    }

    public static void bobleSortering(int[] a){
        int siste = a.length - 1;

        boolean harByttet = true;
        int i = 0;
        while ((i < a.length - 1) && harByttet) {
            harByttet = false;
            for (int j = 0; j < siste; j++){
                if (a[j] > a[j+1]){
                    bytt(a, j, j +1);
                    harByttet = true;
                }
            }

            // Kan skrive return om harByttet == false
            siste--;
            i++;
        }
    }
    public static void main(String[] args){
        int[] tab = {8, 4, 0, 15, 1};
        vis(tab);
        System.out.println(erSortert(tab));
        // plukkSortering(tab);
        bobleSortering(tab);
        vis(tab);
        System.out.println(erSortert(tab));

        int[] b = new int[1000000];
        Random terning = new Random();

        for (int i = 0; i < b.length; i++){
            //b[i] = terning.nextInt(100000);
            b[i] = i;
        }

        // vis(b);
        //plukkSortering(b);
        bobleSortering(b);
        // vis(b);


    }
}
