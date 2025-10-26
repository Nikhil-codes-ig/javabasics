import java.util.*;

public class practise2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the numbber");
        // int num;
        // num = sc.nextInt();
        // if (num < 0) {
        //     System.out.println("it is a negative number ");
        // } else {
        //     System.out.println("it is a positive number ");

        // }
        int year;
        System.out.println("enter the year to check leap or not ");
        year=sc.nextInt();
        if(year%4==0  && year%100!=0 || year%400==0){
            System.out.println("then the year is a leap year");
        }
        else{
            System.out.println("the year is not a leap");
        }
        sc.close(); 
    }

}
