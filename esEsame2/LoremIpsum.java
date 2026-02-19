import java.util.*;
import java.io.*;

/*Sia dato un file in formato .txt che contiene un testo (esempio su EOL):

Scrivere il codice di una classe Java LoremIpsum che:
- legge il testo da un file (con nome arbitrario, non è richiesto chiedere all’utente il
percorso ma si può usare una variabile)
- estrae tutte le parole escludendo la punteggiatura (punto, virgola e spazi) e
- genera 5 file nominati A.txt, E.txt, I.txt, O.txt e U.txt ognuno contenente tutte le
parole che iniziano con la corrispondente vocale, in maiuscolo o minuscolo, e una su
ogni riga. Sono ammessi duplicati. I file possono essere creati nella stessa directory
del file di input o in altre, è ammesso usare percorsi assoluti.
NON scrivere tutto il codice nel metodo main() ma definire un metodo per creare i file e altri
ausiliari se utili.
Nel metodo main(), invece, inizializzare un oggetto della classe LoremIpsum e mostrare il
suo funzionamento*/



class LoremIpsum{
	
	public static void LoremIpsum(){
	
	}
	
	public static String LeggiDaFile(String nomeFile){
		String testo = "";
		
		try{ 
		
		Scanner scf = new Scanner(new File(nomeFile));
		
			while (scf.hasNextLine()) {
				String riga = scf.nextLine();
				testo += riga + "\n";
			}
		scf.close();
		}
		catch (FileNotFoundException e) {
			System.out.println("Attenzione! Il file non esiste");
		}
	
		return testo;

	}
	
	public static void EstraiParoleEScriviSuFile(String testo){
			
		String parola = "";
		int posizione = 0;
		int prossimaPosizione = 0;
		testo = testo + " ";
		
		String[] vocali = {"a", "e", "i","o","u"};
		PrintWriter pw = new PrintWriter("A.txt");
		
		
		for(String element : vocali){
			pw = new PrintWriter(element.toUpperCase() + ".txt");
		}
		
		
		       
		
		prossimaPosizione = testo.indexOf(" ", posizione+1);

		while(prossimaPosizione != -1){
			parola = testo.substring(posizione+1, prossimaPosizione);
			
			
			if(parola.indexOf(".") != -1){
				parola = parola.substring(0, parola.indexOf("."));
			}else if(parola.indexOf(",") != -1){
				parola = parola.substring(0, parola.indexOf(","));
			}
			
			
			switch(parola.charAt(parola.indexOf(0))){
			case 'a':
				pw = new PrintWriter("A.txt");
				pw.println(parola);
			case 'e':
				pw = new PrintWriter("E.txt");
				pw.println(parola);
			}
			
			
			posizione = testo.indexOf(" ", posizione+1);
			prossimaPosizione = testo.indexOf(" ", posizione+1);

			pw.close();
		}
		
	}
	
}

