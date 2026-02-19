import java.io.Console;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;



public class es1011{


    public static int fatt (int n){
        System.out.println("Fibonacci al num " + n);

        if(n==0) 
            return 0;
        else   
            return n * fatt(n-1);
    }

    public static void main(String[] args) {

        
        Scanner scan = new Scanner(System.in); 

        System.out.println("RICORSIONE");
        
        int x = 3;

        System.out.println(fatt(x));


    }

    
}