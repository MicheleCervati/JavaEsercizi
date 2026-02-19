import java.util.*;
import java.io.*;


class test2{
	
	
	static void main(String [] args){
	
		//leggere da un file
		
		String testo = "";
		
		String[] celle; 
		
		Scanner scan = null;
	
		try{
			scan = new Scanner(new File("frutta.csv"));
				
			while(scan.hasNextLine()){
				testo += scan.nextLine();
			}
			
			scan.close();
		}catch(Exception e){
			System.out.println("errore nella lettura del file");
			if(scan != null){
				scan.close();
			}
		}
		
		celle = testo.split(",");
		
		for(int i = 0; i < celle.length; i++){
			System.out.println(i + ": " + celle[i]);
		}
		
		
		
		//scrivi su file
		try{
			PrintWriter pw = new PrintWriter(new File("ciao.txt"));
			
			for(int i = 0; i < celle.length; i++){
				pw.println(i + " = " + celle[i]);
			}
			
			pw.close();
		
		}catch(Exception e){
			System.out.println("Errore nella scrittura del file");
			
		}
	}
	
}
