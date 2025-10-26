public class mat0 {

  public static int lin(){
    int arr[]={4,5,6,7,32,5};
    int key=32;
    // int index;
    for(int i=0;i<arr.length;i++){
        if(arr[i]==key){
            return  i+1;
        }
    }
    return  -1;
  }

  public static void  max(){
    int arrp[]={2,7,4,8,9,3,1};

    int max=arrp[0];
    for(int i=0;i<arrp.length;i++){
        if(arrp[i]>max){
            max=arrp[i];
        }
    }
    System.out.println("the max element is"+max);
}
    
  public static void main(String[] args) {
    int res=lin();
    if(res==-1){
        System.out.println("the element is not present in the list");
    }
    else{
        System.out.println("the element is present at index"+res);
    }
    max();
  }
}
