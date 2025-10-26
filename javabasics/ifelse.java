import java.util.*;;
public class ifelse {
    public static void main(String[] args) {
        // int a, b;
        // a = 10;
        // b = 30;
        // int max;
        // if(a>b){
        //     max=a;
        //     System.out.println("a is maximumm");
            
        // }
        // else{
        //     max=b;
        //     System.out.println("b is maximumm");
        // }
        // //System.out.println("the max of a and b is "+ max);
        // int x=421;
        // if(x%2==0){
        //     System.out.println("the number is even ");

        // }
        // else{
        //     System.out.println("the number is odd");
        // }
        Scanner sc=new Scanner(System.in);
        // System.out.println("enter your salary to calculate your tax deduction ");
        // int salary=sc.nextInt();
        // double tax;
        // System.out.println((20/100)*salary);
        // if(salary<500000){
        //     System.out.println("you have no tax to pay");

        // }
        // else if (salary>500000 &&  salary<1000000){
        //     tax=(0.2)*salary;
        //     System.out.println("you are paying "+tax +"as your tax");
        //     System.out.println("your actual salary is "+(salary-tax));
        // }
        // else{
        //     tax=(0.3*salary);
        //     System.out.println("you are paying "+tax +"as your tax");
        //     System.out.println("your actual salary is "+(salary-tax));

        // }
        int a,b,c;
        System.out.println("enter a b c ");
        a=sc.nextInt();
        b=sc.nextInt();
        c=sc.nextInt();
        
        if(a>b && a>c){
            System.out.println("a is the greatest number ");
        }
        else if (b>a && b>c){
                System.out.println("b is the greatest number ");
                
            }
            else{
            System.out.println("c is the greatest number ");

        }
        sc.close();

    }

}
