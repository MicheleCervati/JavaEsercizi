/*
Definire un metodo ricorsivo che prende in input due vettori di interi A e B e restituisce true 
se A e B hanno la stessa dimensione e il vettore A contiene tutti e soli gli elementi di B ma in 
ordine inverso. Il metodo restituisce false in caso contrario. Ad esempio se A = [1, 2, 3] e B = [3, 2, 1] 
ritorna true, mentre se A = [1, 2, 2] e B = [2, 1] ritorna false.
E’ ammesso fare overloading del metodo ma non usare metodi ausiliari.
*/

import java.util.*;
import java.io.*;


class Ricorsione2{
	
	static boolean result = false;
	
	static boolean ControllaVettori(int [] A, int [] B, int contatore){
		
		if(contatore == (B.length-1)){
			result = true;
		}
		
		if(A[contatore] == B[B.length - 1 - contatore] && !result){
			ControllaVettori(A, B, contatore+1);
		}
		
		return result;
	}

	static boolean ControllaVettori(int [] A, int [] B){
		
		int contatore = 0;
		
		boolean result = false;;
		
		if(A.length == B.length){
			 return ControllaVettori(A, B, contatore);
		}
		
		return false;
	}
	
	
	static void main(String [] args){
		int [] A = {1, 2, 3, 4, 5};
		int [] B = {5, 4, 3, 9, 1};
		
		System.out.println("l'output e': " + ControllaVettori(A,B));
		
	}

}