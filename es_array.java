import java.io.Console;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;



public class es_array{

    public static void main(String[] args) {

        
        Scanner scan = new Scanner(System.in); 

        int N = 0;

        System.out.println("INSERISCI N: ");

        N = scan.nextInt();

        int [][] A = new int [N][N];

        caricaMatrice(A);


        stampaMatrice(A);

        System.out.println("\n\n\n");

        stampaSeUguali(A, N);

    }

public static void caricaMatrice(int[][] A){
    Random rand = new Random();
    for (int i = 0; i < A.length; i++) {
        for (int j = 0; j < A[i].length; j++) {
            A[i][j] = rand.nextInt(14) - 3;
        }
    }
}

    public static void stampaMatrice(int[][] A){
        System.out.println("Matrice:");
        System.out.println("─────────────────────────");
        for(int i = 0; i < A.length; i++){
            for(int j = 0; j < A[i].length; j++){
                System.out.printf("%4d ", A[i][j]);
            }
            System.out.println();
        }
        System.out.println("─────────────────────────");
    }

    public static void stampaSeUguali(int [][] A, int N) {
        int [] sommaRiga = new int[N];
        int [] sommaColonna = new int[N];

        // Calcola la somma di ogni riga
        for(int i = 0; i < N; i++){
            for(int j = 0; j < N; j++){
                sommaRiga[i] += A[i][j];
            }
        }

        // Calcola la somma di ogni colonna
        for(int j = 0; j < N; j++){
            for(int i = 0; i < N; i++){
                sommaColonna[j] += A[i][j];
            }
        }

        // Stampa gli elementi della riga i se sommaRiga[i] == sommaColonna[j]
        for(int i = 0; i < N; i++){
            for(int j = 0; j < N; j++){
                if(sommaRiga[i] == sommaColonna[j]){
                    System.out.println("Riga " + i + " ha somma uguale alla colonna " + j + ":");
                    for(int k = 0; k < N; k++){
                        System.out.print(A[i][k] + " ");
                    }
                    System.out.println();
                    break; // Stampa la riga solo una volta
                }
            }
        }
    }

}