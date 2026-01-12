import java.util.Random;
import java.util.Scanner;

public class Arrayinteri {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int[] array = new int[5];
        for (int i=0; i<array.length; i++){
            array[i]= rand.nextInt(10)+1;
        }
        while(true){
            System.out.println("Array attuale: ");
            for (int i=0;i<array.length;i++){
                System.out.println(array[i]+ " ");
            }
            System.out.println();
            System.out.println("inserisci posizione da modificare (0-4) o -1 per uscire: " );
            int posizione =sc.nextInt();
            if(posizione ==-1)break;
            System.out.println("inseisci nuovo valore: ");
            int valore = sc.nextInt();
            try {array[posizione]=valore; } cath (ArrayException){
                Sistem.out.println("Errore: posizione non valida");
            }
    }
}
System.out.println("programma terminato");
    sc.close();
