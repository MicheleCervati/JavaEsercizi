import java.util.Scanner;

public class EsStringhe {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Inserisci una stringa: ");
        String s1 = scan.nextLine();

        // Convertiamo la stringa in array di caratteri
        char[] chars = s1.toCharArray();

        // Troviamo l'indice del primo carattere non spazio
        int start = 0;
        while (start < chars.length && chars[start] == ' ') {
            start++;
        }

        // Costruiamo la nuova stringa senza spazi iniziali
        StringBuilder result = new StringBuilder(); // più efficiente di concatenare con +
        for (int i = start; i < chars.length; i++) {
            result.append(chars[i]);
        }

        System.out.println("Stringa senza spazi iniziali: '" + result.toString() + "'");

        scan.close();
    }
}
