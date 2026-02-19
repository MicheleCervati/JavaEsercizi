/*
Scrivere un metodo ricorsivo che presi in input un array A di numeri interi ≥0 (non si
richiedono controlli) e un numero double K ritorni il massimo elemento di A che sia minore o
uguale di K. Se tutti i valori di A sono maggiori di K, deve ritornare -1. E’ possibile fare
overloading del metodo, ma non è ammesso usare metodi ausiliari.
Ad es., se A = [57, 8, 4, 21, 10, 0] e K = 18.3, il metodo deve restituire 10.
E’ possibile fare overloading del metodo, ma non è ammesso usare metodi ausiliari

*/

import java.util.*;
import java.io.*;

class es3{
	
	static int max = -1;
	
	private static void TrovaMax(int[] A, double k, int counter){
		
		if(counter < A.length-1){
			if(A[counter] > k && A[counter] > max){
				max = A[counter];
			}
			TrovaMax(A,k,counter+1);
		}
	}
	
	
	private static int TrovaMax(int[] A, double k){
		int counter = 0;
		
		TrovaMax(A, k, counter);
		return max;
	}

	public static void main(String[] args){
		
		int[] A = new int[5];
		double k;
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("insersci k: ");
		k = scan.nextDouble(); 
		
		for(int i = 0; i < 5; i++){
			System.out.println("insersci il numero " + i + ": ");
			A[i] = scan.nextInt();
		}
		
		System.out.println(TrovaMax(A, k));
		
	}


}