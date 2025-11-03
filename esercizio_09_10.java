import java.util.Scanner; 

public class esercizio_09_10 {
    public static void main(String[] args) {
        
    	double x = 0;
    	boolean b = false;
    	
    	Scanner scan = new Scanner(System.in);
    	
    	System.out.println("Inserisci un double x");
    	
    	x = Double.parseDouble(scan.nextLine());
    	
    	System.out.println("Dammi B");
    	
    	b = Boolean.parseBoolean(scan.nextLine());
    	
    	if(b){
    	System.out.println((int) x);
    	}else{
    	System.out.println((int) (x+1));
    	}
    	
    	
    	
       
    }
}