package collezioni;

import java.util.HashMap; // importiamo HashMap, la classe concreta che useremo per la mappa
import java.util.Map;     // importiamo Map, l'interfaccia che useremo come tipo
import java.util.Scanner; 

public class EsercizioMap { 

    public static void main(String[] args) { 

        Map<Integer, String> mappa = new HashMap<>(); // creiamo una mappa vuota: chiave intera, valore stringa
        Scanner scanner = new Scanner(System.in);     

        System.out.println("Inserisci 3 coppie chiave-valore:"); 

        for (int i = 1; i <= 3; i++) { 
            System.out.print("Inserisci la chiave (numero intero): "); 
            int chiave = scanner.nextInt();                             

            System.out.print("Inserisci il valore (stringa): "); // chiediamo il valore
            String valore = scanner.next();                       // leggiamo il valore stringa

            mappa.put(chiave, valore); // aggiungiamo la coppia chiave-valore nella mappa
        }

        System.out.print("\nQuale chiave vuoi cercare? "); 
        int chiaveCercata = scanner.nextInt();              // leggiamo la chiave da cercare

        if (mappa.containsKey(chiaveCercata)) {                      
            System.out.println("Valore trovato: " + mappa.get(chiaveCercata)); 
        } else {                                                                
            System.out.println("Chiave non trovata nella mappa.");             
        }

        scanner.close(); 
    }
}