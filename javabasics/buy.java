import java.util.*;

public class buy {
    public static void buy1() {
        int min = 0;
        int a[] = { 7, 4, 5, 2, 9 };
        for (int i = 0; i < a.length; i++) {
            if (a[0] > a[i]) {
                min = a[i];
            }
        }
        for (int i = 0; i < a.length; i++) {
            while (i < a.length) {
                // System.out.println(a[i]);
                while(a[i] == min) {
                    continue;
                    
                }

                i++;
            }
            if (a[i] - min > 0) {
                System.out.println("this is a buy call with profit" + (a[i] - min));
            }
        }

        // System.out.println(min);

    }

    public static void main(String[] args) {
        buy1();

    }

}
