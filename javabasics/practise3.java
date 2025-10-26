import java.util.*;
public class practise3 {
    public static void main(String[] args) {

        // int oddsum = 0;
        // int evensum = 0;
        // for (int i = 0; i < 20; i++) {
        //     if ((i % 2 == 0)) {
        //         evensum += i;

        //     } else {
        //         oddsum += i;
        //     }

        // }
        // System.out.println("the sum of odd integers " + oddsum);
        // System.out.println("the sum of even integers " + evensum);
        // int fact = 1;
        // for (int j = 5; j > 0; j--) {
        //     fact = fact * j;
            

        // }
        // Scanner sc=new Scanner(System.in);
        // System.out.println("the factorial of numbers are " + fact);
        // System.out.println("enter the number to get the tablr");
        // int num=sc.nextInt();
        // for(int i=1;i<=10;i++){
        //     System.out.println(num*i);
        // }
        //*reverse digit */
        // int num=90124;
        // int revdig=0;
        // while(num>0){
        //     int lastdigit=num%10;
        //     revdig=(revdig*10)+lastdigit;
        //     num=num/10;
        // }
        // System.out.println(revdig);
        Scanner sc=new Scanner(System.in);
        int nu1=1;
        while(nu1%10!=0){
            nu1=sc.nextInt();
        }
        for(int i=0;i<5;i++){
            for(int j=0;j<=i;j++){
                System.out.print("*\t");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println();
        System.out.println();
        for(int i=5;i>0;i--){
            for(int j=i;j>0;j--){
                System.out.print("*\t");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println();
        System.out.println();
       for(int i=0;i<5;i++){
        for(int j=1;j<=i;j++){
            System.out.print(j+"\t" +"");
        }
        System.out.println();
       }
        System.out.println();
        System.out.println();
        System.out.println();
        char ch='A';
       for(int i=0;i<5;i++){
        for(int j=1;j<=i;j++){
            System.out.print(ch+"\t" +"");
            ch++;
        }
        System.out.println();
       }
        sc.close();

    }
}
