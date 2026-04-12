public class functionOverloading {
    public static void main(String[] args) {
        int a=100;
        int b=50;
        product();
        //product(a,b);
    }
    static void product(int a,int b){
        System.out.println(a*b);
    }
    static void product(){
        System.out.println(10*20);
    }
    }
