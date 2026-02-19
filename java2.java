/*3 cat
Scrivere un programma Java che simuli il funzionamento del comando cat
tipico dei sistemi Unix.
Il programma deve chiedere all’utente di inserire i nomi di una serie di
file di testo da utilizzare come input; l’inserimento termina quando l’utente
fornisce una riga vuota. Dopodich´e l’utente inserisce un file di ouput. Una
volta acquisita la lista dei nomi dei file, il programma deve leggere il contenuto di ciascuno di essi, nell’ordine in cui sono stati inseriti, e lo salva sul
file di output.
Se anche uno solo dei file indicati non dovesse esistere oppure non fosse
accessibile, l’intera procedura deve essere interrotta immediatamente, senza
tentare di aprire o leggere i file successivi. Mostrare un messaggio di errore.
Esempio. input1.txt:
Ciao a tutti!
input2.txt:
Ciao Mondo
input3.txt:
Hello world
output.txt:
Ciao a tutti!
Ciao Mondo
Hello world
3.1 Controllo a priori
Controllare a priori che i file di input indicati esistano tutti e il file di output
non esista.*/



import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class java2 {

   public static void main(String[] args){
   	   Scanner scan = new Scanner(System.in);
   	   
   	   ArrayList<String> NomiFileInput = new ArrayList<String>();
   	   String nomeFileOutput = "";
   	   String temp = "";
   	   int i = 1;
   	   do{
   	   System.out.println("Inserisci il nome del file " + i + ": ");
   	   temp = scan.nextLine();
   	   if(temp == ""){
   	   	   break;
   	   }
   	   NomiFileInput.add(temp);
   	   i++;
   	   }while(true);
   	   
   	   do{
   	   System.out.println("Inserisci il nome del file di output: ");
   	   temp = scan.nextLine();
   	   }while(temp == "");
   	   
   	   nomeFileOutput = temp;
   	   
   	   i=0;
   	   try{
   	   
   	   FileWriter myWriter = new FileWriter(new File(nomeFileOutput));
   	   for(String element : NomiFileInput){
   	   	   System.out.println(element);
   	   		Scanner scf = new Scanner(new File(element));  
   	   		while (scf.hasNextLine()) {
				String riga = scf.nextLine();
				    try {
				    	myWriter.write(riga);
				    } catch (IOException e) {
				    	System.out.println("An error occurred.");
				    	e.printStackTrace();
				    }
			}
			myWriter.write("\n==================================================\n");
			scf.close();
			}
   	   
   	   myWriter.close();
   	   }catch(Exception e){
   	   System.out.println("Errore nei file");
   	   e.printStackTrace();
   	   }
  
   	   
   	   /*
   	   	try{ 
		// In questo caso l’eccezione viene gestita
		Scanner scf = new Scanner(new File(nomeFileInput));
		
		while (scf.hasNextLine()) {
				String riga = scf.nextLine();
				System.out.println(riga);
			}
			scf.close();
			}
		catch (FileNotFoundException e) {
		System.out.println("Attenzione! Il file non esiste");
		}
		
		*/
	}
}

