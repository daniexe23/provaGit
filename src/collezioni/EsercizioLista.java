package collezioni;
 

import java.util.ArrayList;// importiamo ArrayList, la classe concreta che useremo per la lista
import java.util.List;     // importiamo List, l'interfaccia che useremo come tipo
import java.util.Scanner;  // importiamo Scanner, per leggere l'input da tastiera

public class EsercizioLista { 

    public static void main(String[] args) { 

        List<Integer> lista = new ArrayList<>(); 
        Scanner scanner = new Scanner(System.in); 
        int numero; // dichiariamo la variabile che conterrà il numero

        System.out.println("Inserisci dei numeri (scrivi -1 per terminare):"); 

        while (true) { // ciclo infinito: continua finché non trova un break
            System.out.print("Numero: "); 
            numero = scanner.nextInt();   // leggiamo e salviamo il numero

            if (numero == -1) { // controlliamo se l'utente ha scritto -1
                break;          // se sì, usciamo dal ciclo: -1 non viene aggiunto alla lista
            }

            lista.add(numero); // aggiungiamo il numero in coda alla lista
        }

        System.out.println("\nLista inserita:"); 
        lista.forEach(n -> System.out.println(n)); // per ogni elemento n della lista, lo stampiamo a schermo

        scanner.close(); // chiudiamo lo Scanner per liberare le risorse di sistema
    }
}

