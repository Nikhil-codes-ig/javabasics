public class buy2 {
    public static int  maxprofit(int a[]){
        int buyp=Integer.MAX_VALUE;
        int maxp=0;
        for(int i=0;i<a.length;i++){
            if(buyp<a[i]){
                int profit=a[i]-buyp;
                maxp=Math.max(maxp,profit);

            }
            else{
                buyp=a[i];
            }
        }
        return maxp;
        
    }
    public static void main(String[] args) {
        int a[]={7,1,5,3,6,4};
        System.out.println(maxprofit(a));
    }
}
