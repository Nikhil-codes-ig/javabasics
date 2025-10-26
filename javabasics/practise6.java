public class practise{
    public static void int7(int a[][]){
        int count=0;
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[0].length;j++){
                if(a[i][j]==7){
                    count++;
                }
                }
            }
            System.out.println(count);
        }

        public static void secondrow(int a[][]){
            int sum=0;
            for(int i=0;i<a[0].length;i++){
                
                sum+=a[1][i];
            }
            System.out.println(sum);
        }
        public static void trans(int a[][]){
            int transpose[][]=new int[a[0].length][a.length];
            for(int i=0;i<a.length;i++){
                for(int j=0;j<a[0].length;j++){
                    transpose[j][i]=a[i][j];
                }
            }
            for(int i=0;i<transpose.length;i++){
                for(int j=0;j<transpose[0].length;j++){
                    System.out.print(transpose[i][j]+" ");
                }
                System.out.println();
            }
        }

    
    public static void main(String args[]){
        int a[][]={
            {1,2,7},
            {7,5,6}
        };
        int7(a);
        secondrow(a);
        trans( a);
}
}
