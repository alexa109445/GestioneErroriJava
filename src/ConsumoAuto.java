import java.util.Scanner;
public class ConsumoAuto {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Inserisci i km percorsi: ");
        double km= sc.nextDouble();
        System.out.println("inserisci i litri consumati: ");
        double litri = sc.nextDouble();
        try{
            double consumo = km / litri;
            System.out.println("consumo lm/litro: " + consumo );

        } catch {
            double consumo = km/litri;
            System.out.println("Errore: non si ouo dividere per 0");
        }
        sc.close();
    }
}
