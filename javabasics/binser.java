public class binser{

    public static int binserch(){
        int a[]={1,2,3,4,5,5,6,7,9};
        int key=6;
        int low=0;
        int high=a.length-1;

        while(low<=high){
            int mid=(low+high)/2;
            if(a[mid]==key){
                return mid;
            }
            else if (a[mid]>key){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return -1;
    }

    public static void rev(){
        int a[]={1,2,3,4,5};
        int start=0;
        int end=a.length-1;
        while(start<end){
            int swap=a[start];
            a[start]=a[end];
            a[end]=swap;
            start++;
            end--;
        }
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
    }
    public static void pair(){
        int a[]={1,2,4,5,6,7,8};

        for(int i=0;i<a.length;i++){
            int curr=a[i];
            for(int j=i+1;j<a.length;j++){
                System.out.println("("+curr+","+ a[j]+")");
            }
        }
    }

    public static void main(String[] args) {
        System.out.println(binserch());
        rev();
        pair();
    }
}