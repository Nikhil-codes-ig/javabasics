public class practise5 {
    public static double count(int a){
        double count=0;
        while(a>0){
            a=a/10;
            count++;
        }
        return count;
    }

    public static int n(int a){
        if(a==1){
            return 1;
        }
        else{
            return n(a-1);
        }
    }

    public static int dec(int a){
        int pow=0;
        int decimal=0;
        while(a>0){
            int lastd=a%10;
            decimal+=lastd*(int)Math.pow(2,pow);
            pow++;
            a=a/10;
        }
        return decimal;
    }
    public static int bin(int a){
        int pow=0;
        int binary=0;
        while(a>0){
            int lastd=a%2;
            binary=binary+(lastd*(int)Math.pow(10,pow));
            pow++;
            a=a/2;
        }
        return binary;
    }

    public static void main(String[] args) {
        System.out.println(count(1253535334));
        System.out.println(n(5));
        System.out.println(dec(1001));
        System.out.println(132/10);
        System.out.println(132%10);
        System.out.println(bin(7));
    }
}
