import java.util.*;

class square1{
    void square(int a){
        System.out.println("the area is  "+ (a*a));
        
    }
}
public class practise1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        square1 sq=new square1();
        int a,b,c;
        System.out.println("enter first number\n");
        a=sc.nextInt();
        System.out.println("enter second number\n");
        b=sc.nextInt();
        System.out.println("enter third number\n");
        c=sc.nextInt();
        int avg=(a+b+c)/3;
        System.out.println("the average of three number is "+ avg);
        sq.square(4);
        sc.close();
    }
}
