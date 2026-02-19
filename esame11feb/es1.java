/*
Generare e stampare due numeri casuali tra 1 e 6, corrispondenti al lancio di due dadi. Se la
loro somma è 7 oppure 11, abbiamo vinto. Se la loro somma è 2, 3 oppure 12, abbiamo
perso. In caso di sconfitta o vittoria partita si conclude.
Altrimenti, ripetere il lancio dei 2 dadi fino a che la somma è 7 (abbiamo perso, partita
conclusa) oppure i due dadi hanno lo stesso valore (abbiamo vinto, partita conclusa).
Esempi di esecuzione:
Primo dado: 3
Secondo dato: 5
Somma 8: si rilanciano i dadi!
Primo dado: 5
Secondo dado: 5
Dadi uguali: abbiamo vinto! :)
Primo dado: 1
Secondo dado: 2
Somma 3: abbiamo perso! :(
E’ ammessa la definizione di metodi ausiliari.

*/

import java.util.*;
import java.io.*;


class es1{
	
	static void main(String[] args){
		
		int a, b;
		
		boolean restart = false;
		
		do{
		a = (int)(Math.random() * 6) + 1;
		b = (int) (Math.random() * 6) + 1;
		switch(a+b){
		case 7:
		case 11:
			System.out.println("VITTORIA numeri usciti: " + a + " - " + b);
			restart = false;
			break;
		case 2:
		case 3:
		case 12:
			System.out.println("SCONFITTA numeri usciti: " + a + " - " + b);
			restart = false;
			break;
		default:
			System.out.println("SI RIGIOCA. numeri usciti " + a + " - " + b);
			restart = true;
			break;
		}
		}while(restart);
	}

}