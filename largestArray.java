package Arrays;
public class largestArray {
    public static void main(String[] args) {
        int[] arr={2,4,3,5,6,9,10,1,1,2};
        int maxi=Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++){
            int current=arr[i];
            //maxi=Math.max(maxi,current);
            if(current>maxi){
                maxi=current;
            }
        }
        System.out.println(maxi);

        }
    }

