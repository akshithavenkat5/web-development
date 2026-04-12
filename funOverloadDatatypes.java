public class funOverloadDatatypes {
    public static void main(String[] args) {
        int a=100;
        int b=50;
        product(2.2,10);
    }
    static void product(int a,int b){
        System.out.println(a*b);
    }
    static void product(double a,double b){
        System.out.println(a*b);
    }
}
    
