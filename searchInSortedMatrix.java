public class searchInSortedMatrix {
    public static void main(String[] args) {
        int[][] arr=new int[4][4];
        int m=4;
        int n=4;
        int c=1;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                arr[i][j]=c++;
            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        int target=10;
        boolean found=false;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(arr[i][j]==target){
                    System.out.println("element is found:("+i+","+j+")");
                    found=true;
                }
            }
        }
        if(!found){
            System.out.println("element not found");
        }
    }
}