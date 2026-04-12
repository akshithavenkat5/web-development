package Arrays;

public class reverseArray {
     public static void main(String[] args){
        int[] arr={1,2,3,4,5,6,7};
        //findPairs(arr,7);
        subArrays(arr);
       /*reverse(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+"");
        }*/
    }
    static void subArrays(int[]array sum){
        for(inti=0;i<array.length;i++){
            for(int j=i;j<array.length;j++){
                for(int k=i;i<=j,i++);
                System.out.println(arr[j]+"");
            }
            System.out.println();
        }
    }
    static void findPairs(int[] array, int sum){
        for(int i=0;i<array.length;i++){
            for(int j=i+1;j<array.length;j++){
                if(array[i] + array[j]==sum){
                    System.out.println(i+""+j);
                }
            }
        }
    }
    static void reverse(int[] array){
        int low=0;
        int high=array.length-1;
        while (low<high){
            int temp=array[low];
            array[low]=array[high];
            array[high]=temp;
            /*int temp=b;
            b=a;
            a=temp;*/
            low++;
            high--;
       }
    }
}
