public class Buy1 {
    public static void buy1() {
        int a[] = { 7,1,5,3,6,4};
        
        // Step 1: Find the minimum price and its index
        int min = a[0];
        int minIndex = 0;
        for (int i = 1; i < a.length; i++) {
            if (a[i] < min) {
                min = a[i];
                minIndex = i;
            }
        }
        System.out.println(min);
        System.out.println(minIndex);
        
        int min1=0;
        int profit=0;
        int max=a[minIndex+1];
        // Step 2: Check future prices to find a potential sell point
        for (int i = minIndex + 1; i < a.length; i++) {
            if(a[i]>=max){
                max=a[i];
            }
        }
        if((max-min)>0){
            profit=max-min;
        }
        System.out.println(profit);
        // System.out.println("this is a buy call with profit" + min1);
    }

    public static void main(String[] args) {
        buy1();
    }
}
