import java.util.*;

public class Calc{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first num :"  );
        int i = sc.nextInt();
        System.out.println("Enter second num :"  );
        int j = sc.nextInt();
        System.out.println("Addition of " +i +" "+j +" is "+(i+j) );
        System.out.println("Multiplication of " +i +" "+j +" is "+(i*j) );
    }

}
