import java.util.*;
import java.io.*;

class test {

	static void main(String[] args) {

		String testo = "";

		//lettura file csv
		try {
			Scanner scan = new Scanner(new File("frutta.csv"));

			while (scan.hasNextLine()) {
				testo += scan.nextLine();
			}
			scan.close();
		} catch (Exception e) {}

		String[] celle = testo.split(",");

		for (String cella : celle) {
			System.out.println(cella);
		}

		//scrittura di un file 
		String s = "khbhsildblkhsadblashdbv";
		PrintWriter p;
		try {
			p = new PrintWriter(new FileWriter("test.txt"));
			
			p.println("CICCIOGAMER89");
			
			p.close();
		} catch (Exception e) {

		}

	}

}