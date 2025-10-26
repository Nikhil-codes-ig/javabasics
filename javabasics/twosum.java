public class twosum {
    public static void sum() {
        int key = 9;
        int a[] = { 1, 5, 2, 3, 6, 3, 7, 2, -3, -5, -2, -1, -7, -8 };
        // for(int i=0;i<a.length;i++){
        // for(int j=a.length-1;j>=0;j--){
        // if(a[j]+a[i]==key){
        // System.out.println("the two sum is "+a[i]+" and "+a[j]);
        // }

        // }
        // }
        for (int i = 0; i < a.length; i++) {
            for (int j = a.length - 1; j >= 0; j--) {
                if (a[j] + a[i] == 0) {
                    System.out.println("the two sum is " + a[i] + " and " + a[j]);
                }

            }
        }
    }

    public static void main(String[] args) {
        sum();
    }
}
