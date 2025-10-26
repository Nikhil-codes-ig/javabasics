public class arraypract {
    public static void double1(){
        int n[]={1,2,3,5,4,6,7};
        int count=0;
        for(int i=0;i<n.length;i++){
            for(int j=n.length-1;j>=i+1;j--){
                if(n[i]==n[j]){
                    count++;
                }
            }
        }
        if(count>=1){
            System.out.println("true");
        }
        else{
            System.out.println("false");
        }
    }

    public static void main(String[] args) {
        double1();
    }
}
