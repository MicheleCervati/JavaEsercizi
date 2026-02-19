/*

Esercizio 4a (solo iscritti a.a. 2024/25 - Programmazione)
Siano dati i due file .csv disponibili su EOL che contengono rispettivamente dati relativi a
terremoti (terremoti.csv) e alle province italiane (province.csv).
Di seguito un breve estratto di terremoti.csv
#EventID;Time;Latitude;Longitude;Depth/Km;Magnitude;EventLocationName
23106431;2019-09-18T14:47:25.540000;43.4782;13.1653;9.9;1.1;2 km SE Castelbellino (AN)
23106051;2019-09-18T13:36:39.850000;44.179;10.1993;9.0;1.5;1 km NW Minucciano (LU)
23105621;2019-09-18T12:12:06.980000;42.9555;13.3508;17.9;0.7;1 km NE Montefortino (FM)
E di province.csv
1;Torino;TO
1;Vercelli;VC
1;Novara;NO
1;Cuneo;CN
2;Ancora;AN
7;Lucca;LU
Scrivere il codice di una classe Java StoricoTerremoti con i metodi per:
1. leggere i dati dai file e memorizzarli nelle opportune strutture dati. Il percorso dei
due file è memorizzato in due variabili e non è necessario chiedere all’utente da
terminale
2. calcolare la media della magnitudo di tutti terremoti registrati in una data località. Il
metodo prende in input il nome di una località (Stringa, nella colonna
EventLocationName) e restituisce un valore double. Semplificazione: è sufficiente
verificare che il nome della località sia contenuto in EventLocationName e omonimi e
nomi parziali sono considerati come la stessa località; non è richiesto gestire le
province;
3. stampare a video i dati di tutti i terremoti registrati in una data provincia.
IMPORTANTE: il metodo prende in input il nome di una provincia e non la sigla. Si
richiede quindi usare il file province.csv per identificare e filtrare opportunamente i
dati.
Suggerimento: il metodo split della classe String ritorna un array di token separati da un
delimitatore (passato come parametro).
NON scrivere tutto il codice nel metodo main() ma definire opportunamente i metodi, inclusi
metodi ausiliari se ritenuti utili.
Nel metodo main(), invece, inizializzare un oggetto della classe StoricoTerremoti e mostrare
il funzionamento dei metodi.


*/


import java.util.*;
import java.io.*;


class StoricoTerremoti{
	
	private ArrayList<Integer> eventID;
	
	public StoricoTerremoti(){
		eventID = new ArrayList<>();
	} 
	
	public void incrementaID(int k){
		eventID.add(k);
	}
	
	public void stampaArray(){
		
		for(int element : eventID){
			System.out.println(element);
		}
	}
	
	public void stampaNumID(int posizione){
		System.out.println(eventID.get(posizione));
	}
	
	public void ScriviSuFile(String nomeFile){
		try{
		PrintWriter pw = new PrintWriter(new FileWriter(nomeFile));
		
		for(int i = 0; i < eventID.size(); i++){
			pw.println("numero " + i + ": " + eventID.get(i)); 
		}
		
		pw.close();
		}catch(Exception e){
			System.out.println("errore");
		}
	}
	
	
	public void LeggiDaFile(String nomeFile){
		
		try{
		Scanner scan = new Scanner(new File(nomeFile));
		
		while(scan.hasNextLine()){
			System.out.println(scan.nextLine());
		}
		}catch(Exception e){
		System.out.println("errore");
		}
	}
}