public class rainwater{


    public static int trapwater(int height[]){
        //calculaet left max
        int leftmax[]=new int[height.length];
        leftmax[0]=height[0];
        for(int i=1;i<height.length;i++){
            leftmax[i]=Math.max(leftmax[i-1], height[i]);
        }
        //calculaet right max
        int rightmax[] =new int[height.length];
        rightmax[height.length-1]=height[height.length-1];
        for(int j=height.length-2;j>=0;j--){
            rightmax[j]=Math.max(rightmax[j+1],height[j]);
        }
        //calculaet trapped water
        int trappedwater=0;
        for(int i=0;i<height.length;i++){
            int waterlevel=Math.min(leftmax[i],rightmax[i]);
            trappedwater+=waterlevel-height[i];

        }
        return trappedwater;

    }

    public static void main(String[] args) {
        int height[]={4,2,0,6,3,2,5};
        System.out.println(trapwater(height));

    }
}