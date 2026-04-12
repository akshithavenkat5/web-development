import java.util.Scanner;
public class first {
    public void main(String[] args) {
        String name = "Hello World!";
        Scanner sc=new Scanner(System.in);
        String nameAsInput=sc.next();
        System.out.println(nameAsInput);
        System.out.println(nameAsInput.charAt(2)+"is my length");
    }
    
}
