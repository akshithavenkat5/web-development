public class linearSearch {
    public static void main(String[] args) {
        int[] arr={10,2,5,6,3,5,8};
        int target=6;
        for(int i=0;i<arr.length;i++){
            if(arr[i]== target){
                System.out.println(i+ "Element is found");
                break;
            }
        }

        
    }
}
