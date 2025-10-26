import java.util.*;

public class method {
    public void greet() {
        System.out.println("hello");

    }

    public int sum(int a, int b) { // the variables passed here are called parameters/ formal parameters
        return a + b;

    }

    public int prod(int a, int b) {
        return a * b;
    }

    public int fact(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        return fact;
    }
    public int bincof(int n,int r){
        int nfact=fact(n);
        int rfact=fact(r);
        int nmr=fact(n-r);
        return (nfact/(rfact*nmr));
    }

    public static void main(String[] args) {
        method obj = new method();
        obj.greet();
        obj.greet();
        obj.greet();
        obj.greet();
        obj.greet();
        int a, b;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value of a and b");
        a = sc.nextInt();

        b = sc.nextInt();
        int res = obj.sum(a, b); // the values passed here are called arguments / actual parameters
        int prodres = obj.prod(a, b); // the values passed here are called arguments / actual parameters
        int factres = obj.fact(a);
        System.out.println(factres);
        int bincofres=obj.bincof(a, b);
        System.out.println(bincofres);
        System.out.println(res);
        System.out.println(prodres);


        sc.close();
    }
}
