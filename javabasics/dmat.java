import java.util.*;
public class dmat{
    public static void main(String[] args) {
        int dmat[][]= new int[3][3];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                dmat[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.print(dmat[i][j]+" ");
            }
            System.out.println();
    }
}
}