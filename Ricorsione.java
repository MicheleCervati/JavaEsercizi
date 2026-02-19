/*
Scrivere un metodo ricorsivo che prende un array di interi e
restituisce la somma dei quadrati dei numeri in posizione
dispari
*/




class Ricorsione{
	
	static private int somma = 0;
	
	static int sommaQuadrati(int [] N, int contatore){
		
		System.out.println("somma': " + somma);
		
		if(contatore < N.length){
			if(contatore % 2 == 0){
				sommaQuadrati(N, contatore+1);
			} 
			else
			{
				somma += N[contatore] * N[contatore]; 
				sommaQuadrati(N, contatore+1);
			}
		}
		
		return somma;
	}
	
	
	static int SommaQuadratiDispari(int [] N){
		int contatore = 0;
		
		return sommaQuadrati(N, contatore);
		
	}

	static void main(String [] args){
		int [] N = {3, 5, 8, 2};
		
		/*somma attesa = 25 + 4 = 29*/
		
		System.out.println("La somma dei quadrati degli elementi in posizione dispari e': " + SommaQuadratiDispari(N));
		
		
	}
	
}