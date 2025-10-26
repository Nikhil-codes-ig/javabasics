public class diagnolsum {
    public static  void sum(int a[][]){
        int sum=0;
        // for(int i=0;i<a.length;i++){
        //     for(int j=0;j<a[0].length;j++){
        //         if(i==j || i+j==a.length-1){
        //             sum+=a[i][j];
        //         }
        //     }
        // }

        for(int i=0;i<a.length;i++){
            
            sum+=a[i][i];
            sum+=a[i][a.length-i-1];
        }
        
        System.out.println(sum);
    } 

    public static void main(String[] args) {
        int a[][]={
            {1,2,3},
            {1,2,3},
            {1,2,3}
            
        };
        sum(a);
    }
}
