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


public class es4{

	public static void main(String[] args){
		
		NegozioFrutta nf = new NegozioFrutta();
		
		final String FILE_INPUT = "frutta.csv";
		
		System.out.println(NegozioFrutta.LeggiDatiDaFile(FILE_INPUT));
		
		NegozioFrutta.StampaCodici(FILE_INPUT);
		
		NegozioFrutta.StampaSuFile("apple", FILE_INPUT);
	}
	
}