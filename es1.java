import java.util.Scanner;

class es1 {
    public static void main(String[] args) {
    	
    	float num1, num2 = 0;
        
        Scanner myObj = new Scanner(System.in);  // Crea lo Scanner
        
        System.out.println("Inserisci il primo numero:");
        num1 = myObj.nextFloat();  // Leggi e converti il primo numero
        
        System.out.println("Inserisci il secondo numero:");
        num2 = myObj.nextFloat();  // Leggi e converti il secondo numero
        
        // Operatore ternario
        int result = (num1 == (num2 * 2) || num1 <= 0) ? 1 : 0;
        
        System.out.println("Il risultato: " + result);
        
        myObj.close();  // Chiudi lo Scanner
    }
}
