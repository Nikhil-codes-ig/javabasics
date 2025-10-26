public class practise4 {

    public static int avg(int a, int b, int c) {
        return (a + b + c) / 3;
    }

    public static boolean even(int a) {
        if (a % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean pal(int a) {
        // boolean ispal;
        int rev = 0;
        int temp = a;
        while (a > 0) {
            int dig = a % 10;
            rev = rev * 10 + dig;
            a = a / 10;
        }
        if (temp == rev) {
            return true;
        } else {
            return false;
        }
    }

    public static int sum(int a) {
        int sum = 0;
        while (a > 0) {
            int dig = a % 10;
            sum += dig;
            a = a / 10;
        }
        return sum;
    }

    public static int max(int[] a) {
        int max = a[0];
        for (int i = 0; i < a.length; i++) {
            if (a[i] > max) {
                max = a[i];
            }
        }
        return max;
    }

    public static int scndmax(int[] a) {
        int max = a[0];
        int scndmax = a[0];
        for (int i = 0; i < a.length; i++) {
            if (a[i] > max) {
                max = a[i];
            }

        }
        for (int j = 0; j < a.length; j++) {

            if (a[j] < max && a[j] > scndmax) {
                scndmax = a[j];
            }

        }
        return scndmax;
    }

    public static void dup(int [] a){
        for(int i=0;i<a.length;i++){
            for(int j=i+1;j<a.length;j++){
                if(a[i]==a[j]){
                    System.out.println("the duplicate element is "+a[i]);
                }
            }
        }
    }

    public static boolean sorted(int[] a) {
    for (int i = 0; i < a.length - 1; i++) {
        if (a[i] > a[i + 1]) {
            return false; // not sorted
        }
    }
    return true; // sorted
}

// public static void union(int [] a, int [] b){
//     int [] c={};
//     for(int i=0;i<a.length-1;i++){
//         for(int j=0;j<b.length-1;j++){
//             if(a[i]!=a[j]){
//                 c[j]=a[i];
//             }
//         }
//     }
//     System.out.println("the union of the elements is ");
//     for(int i=0;i<c.length;i++){
//         System.out.println(c[i]);
//     }
    
// }

    //   public static int sum(int n){}




    public static void main(String[] args) {
        int a = 10;
        int b = 30;
        int c = 50;
        int[] arr = { 42, 2, 3, 4, 6, 7, 8, 9 };
        int[] arr1 = { 34, 2, 3, 4, 104, 6, 7, 8 };
        System.out.println(avg(a, b, c));
        System.out.println(even(52));
        System.out.println(pal(3213));
        System.out.println(sum(343242));
        System.out.println("the largest eleemnt in the array is " + max(arr));
        System.out.println("the 2nd largest eleemnt in the array is " + scndmax(arr));
        System.out.println("the array is sorted or not ? "+sorted(arr));
       // union(arr, arr1);
    }
}
