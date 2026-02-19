/*
Sia dato un file in formato .csv contenenti dati strutturati come segue:
fruit,kg,boxes,city
orange,10,10,Rome (it)
apple,20,5,Rome (it)
apple,30,2,Rome (it)
pear,30,12,London (uk)
orange,12,11,Paris (fr)
apple,25,6,Paris (fr)
blueberry,33,15,Rome (it)
pear,11,15,Berlin (de)
apple,7,15,Berlin (de)
Caratteristiche del file:
• la prima riga contiene l’intestazione
• ogni riga successiva contiene quattro valori (sempre presenti) e indica
i dati relativi ad un ordine di frutta: la frutta ordinata, i kg contenuti
in ogni scatola, il numero di scatole e la citt`a, con codice della nazione
tra parentesi, da cui proviene l’ordine
• la stessa frutta pu`o essere ordinata pi`u volte, anche nella stessa citt`a
Scrivere il codice di una classe Java NegozioFrutta con i metodi per:
• leggere i dati da un file, dopo aver chiesto il nome del file all’utente
(da terminale)
• stampare su terminale la lista dei codici di tutte le nazioni da cui
provengono gli ordini, senza duplicati
• salvare in un file separato tutte le righe corrispondenti ad una specifica
frutta. La frutta da estrarre viene chiesta all’utente e il file si chiama
<nomefrutta>.csv. Il file creato ha la stessa riga di intestazione del
file di input. I file possono essere creati nella stessa directory del file
di input o in altre, `e ammesso usare percorsi assoluti.
NON scrivere tutto il codice nel metodo main() ma definire opportunamente i metodi, inclusi metodi ausiliari se ritenuti utili. Nel metodo main(),
invece, inizializzare un oggetto della classe NegozioFrutta e mostrare il suo
funzionamento.

*/


import java.util.*;
import java.io.*;



class NegozioFrutta{
	
	public void NegozioFrutta(){
	
	}

	public static String LeggiDatiDaFile(String nomeFile){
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
	
	/*stampare su terminale la lista dei codici di tutte le nazioni da cui
provengono gli ordini, senza duplicati*/
	
	public static String StampaCodici(String nomeFile){
		String testoFile = LeggiDatiDaFile(nomeFile);
		
		String paesi = "";
		
		ArrayList<String> ListaPaesi = new ArrayList<String>();
		
		int posizioneParentesi = testoFile.indexOf("(");
		boolean flagPaese = true;
		
		while(posizioneParentesi > 0){
			paesi = testoFile.substring(posizioneParentesi+1, posizioneParentesi + 3);
			
			for(String element : ListaPaesi){
				if(element.equals(paesi)){
					flagPaese = false;
				}
			}
			
			if(flagPaese){
				ListaPaesi.add(paesi);
			}
			
			flagPaese = true;
			posizioneParentesi = testoFile.indexOf("(", posizioneParentesi+1);
		}
		
		
		for(String element : ListaPaesi){
				System.out.println(element);
			}
		
		return "ciao";
	}
	
	/*
	• salvare in un file separato tutte le righe corrispondenti ad una specifica
frutta. La frutta da estrarre viene chiesta all’utente e il file si chiama
<nomefrutta>.csv. Il file creato ha la stessa riga di intestazione del
file di input. I file possono essere creati nella stessa directory del file
di input o in altre, `e ammesso usare percorsi assoluti.
	*/
	
	
	public static boolean StampaSuFile(String nomeFrutto, String nomeFile){
		String testoFile = LeggiDatiDaFile(nomeFile);
		try{
		PrintWriter out = new PrintWriter(nomeFrutto + ".csv");
		
		String riga = "";
		
		
		int posizioneFrutto = testoFile.indexOf(nomeFrutto);
		
		while(posizioneFrutto > 0){
			riga = testoFile.substring(posizioneFrutto, testoFile.indexOf("\n", posizioneFrutto));
			out.println(riga);		
			posizioneFrutto = testoFile.indexOf(nomeFrutto, posizioneFrutto+1);
		}
		
		out.close();
		}catch(Exception e){
			System.out.println("errore nell'apertura dei file");
		}
		return true;
	}
	
	
}