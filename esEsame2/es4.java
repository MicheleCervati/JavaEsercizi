/*Sia dato un file in formato .txt che contiene un testo (esempio su EOL):
Lorem ipsum dolor sit amet, consectetur adipiscing elit. Aliquam id maximus elit, eu auctor
elit. Sed nec imperdiet libero, id pharetra risus. Morbi ac euismod dui, eget tempus massa.
Mauris diam erat, volutpat nec cursus quis, consectetur in metus. Vestibulum quis
consectetur nunc, quis dignissim velit. Cras a elementum neque, eget iaculis eros. Nulla
blandit non mauris id convallis.
Cras nisl nulla, laoreet sed mauris sit amet, egestas iaculis tortor. Aliquam fringilla augue sed
orci tempus rhoncus. Suspendisse pharetra pellentesque arcu, eu sollicitudin sem sollicitudin
vitae. Vivamus nec est faucibus nisi condimentum pharetra eu vitae urna. Donec diam justo,
euismod vitae venenatis ac, blandit id nibh. Mauris ut neque viverra, mattis risus id,
venenatis leo. Cras posuere tempor neque a euismod. Nunc hendrerit imperdiet sagittis.
Aliquam at sapien leo. Pellentesque habitant morbi tristique senectus et netus et malesuada
fames ac turpis egestas. Sed ante turpis, dignissim sed eros ac, vehicula tempus metus. In
justo turpis, accumsan sed feugiat vel, sagittis a justo.
Quisque eget risus elit. Quisque quis pellentesque dui. Cras dapibus sagittis congue.
Phasellus eget mauris euismod, iaculis lectus quis, malesuada ipsum. Aliquam accumsan
nulla non turpis feugiat, vitae malesuada tellus laoreet. Aliquam quis blandit dui, quis
vulputate dolor. Aliquam blandit rutrum dapibus. Praesent pharetra porttitor magna, in
pulvinar nibh imperdiet at. Suspendisse viverra purus quis leo lobortis euismod. Nam aliquet
sed libero lobortis placerat. Nunc eros turpis, cursus a dui et, blandit tincidunt tortor. Cras
eget ipsum a ante aliquet tempor. Mauris gravida enim ut quam feugiat, ut iaculis ex egestas.
Etiam non fermentum massa, ut ultricies lorem. Nulla facilisi. Aliquam erat volutpat.
Pellentesque nulla arcu, iaculis nec pulvinar sed, ullamcorper eu justo. Integer vitae nunc
consequat, mattis enim eget, lacinia odio. Suspendisse rhoncus tortor sed molestie pulvinar.
Nunc scelerisque purus leo, et aliquam enim cursus quis. Etiam ullamcorper tortor dui.
Curabitur hendrerit nisi mi, nec lobortis urna ornare id. Quisque erat arcu, fringilla vel ante
non, rhoncus pulvinar enim. In quis blandit est. Orci varius natoque penatibus et magnis dis
parturient montes, nascetur ridiculus mus. Duis fringilla est sit amet egestas luctus. Morbi vel
malesuada libero.
Scrivere il codice di una classe Java LoremIpsum che:
- legge il testo da un file (con nome arbitrario, non è richiesto chiedere all’utente il
percorso ma si può usare una variabile)
- estrae tutte le parole escludendo la punteggiatura (punto, virgola e spazi) e
- genera 5 file nominati A.txt, E.txt, I.txt, O.txt e U.txt ognuno contenente tutte le
parole che iniziano con la corrispondente vocale, in maiuscolo o minuscolo, e una su
ogni riga. Sono ammessi duplicati. I file possono essere creati nella stessa directory
del file di input o in altre, è ammesso usare percorsi assoluti.
NON scrivere tutto il codice nel metodo main() ma definire un metodo per creare i file e altri
ausiliari se utili.
Nel metodo main(), invece, inizializzare un oggetto della classe LoremIpsum e mostrare il
suo funzionamento*/

import java.util.*;
import java.io.*;

class es4{
	public static void main(String[] args){
		
		LoremIpsum li = new LoremIpsum();
		
		String nomeFile = "testo.txt";

		li.EstraiParoleEScriviSuFile(li.LeggiDaFile(nomeFile));
	}

}