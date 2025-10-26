import java.util.*;;
public class switch1{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int choice;
        System.out.println("enter your choice \n 1:addition 2:subtract \n 3:multiply \n");
        choice=sc.nextInt();
        int a,b;
        System.out.println("enter the values of a and b:");
        a=sc.nextInt();
        b=sc.nextInt();
        switch(choice){
            case 1:
            System.out.println("the sum of a and b is "+(a+b));
            break;
            case 2:
            System.out.println("the diffrence of a and b is "+(a-b));
            break;
            case 3:
            System.out.println("the product of a and b is "+(a*b));
            break;
            case 4:
            System.out.println("the division  of a and b is "+(a/b));
            break;
            default:
            System.out.println("enter a valid option");
        }
        sc.close();
    }
}