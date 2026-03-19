package collezioni; 


import java.util.HashSet; // importiamo HashSet, la classe concreta che useremo per l'insieme
import java.util.Set;     // importiamo Set, l'interfaccia che useremo come tipo
import java.util.Scanner; 

public class EsercizioSet { 

    public static void main(String[] args) { 

        Set<Integer> insieme = new HashSet<>(); // creiamo una lista vuota che conterrà numeri interi
        Scanner scanner = new Scanner(System.in); 
        int numero; 

        System.out.println("Inserisci dei numeri (scrivi -1 per terminare):"); 

        while (true) { 
            System.out.print("Numero: ");  
            numero = scanner.nextInt();    // leggiamo e salviamo il numero

            if (numero == -1) { // controlliamo se l'utente ha scritto -1
                break;          // se sì, usciamo dal ciclo: -1 non viene aggiunto alla lista
            }

            boolean aggiunto = insieme.add(numero); // tentiamo di aggiungere il numero all'insieme

            if (aggiunto) { // se aggiunto è true, il numero era nuovo
                System.out.println(numero + " aggiunto all'insieme."); // confermiamo l'inserimento
            } else { // se aggiunto è false, il numero era già presente
                System.out.println(numero + " già presente! I duplicati non vengono aggiunti."); // avvisiamo l'utente
            }
        }

        System.out.println("\nInsieme finale:"); // stampiamo un'intestazione prima dell'insieme
        insieme.forEach(n -> System.out.println(n)); // per ogni elemento n dell'insieme, lo stampiamo

        scanner.close(); // chiudiamo lo Scanner per liberare le risorse di sistema
    }
}