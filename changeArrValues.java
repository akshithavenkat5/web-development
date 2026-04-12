public class changeArrValues{
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7,8,9,10};
        changeArrValues(arr);for(int i=0;i<=9;i++){
            System.out.print(arr[i]+" ");
        }
    }
    static void changeArrValues(int[] a){
        a[0]=1000;
    }
}

