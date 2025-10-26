public class maxsum {
    
    // public static void maxsum(){
    //     int num[]={1,-1,0,4,2,5,7,-9,4,2};
    //     int max=0;
    //     for(int i=0;i<=num.length;i++){
    //         for(int j=0;j<num.length;j++){
    //             if((num[i]+num[j])>max){
    //                 max=(num[i]+num[j]);
    //             }
    //         }

    //     }
    //     System.out.println("the max sum of sub array is "+max);
    // }
    // public static void main(String[] args) {
    //     maxsum();
    // }

   public void  maxsumsub(int n[]){
    int maxsum=0;
    for(int i=0;i<n.length;i++){
        int start=i;
        for(int j=0;j<n.length;j++){
            int currsum=0;
            int end=j;
            for(int k=start;k<end;k++){
                currsum+=n[k];
            }
            if(maxsum<currsum){
                maxsum=currsum;
            }
        }
    }
    System.out.println("the max sum is "+maxsum);

    }
    public static void main(String[] args) {
        maxsum m=new maxsum();
        int arr[]={1,-2,3,4,-5,6};
        m.maxsumsub(arr);
    }
}
