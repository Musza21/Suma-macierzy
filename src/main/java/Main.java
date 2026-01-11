import java.util.Scanner;

public class Main 
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj liczbę wierszy macierzy: ");
        int wiersze = scanner.nextInt();

        System.out.print("Podaj liczbę kolumn macierzy: ");
        int kolumny = scanner.nextInt();
        int[][] macierz = new int[wiersze][kolumny];


        System.out.println("Podaj elementy macierzy:");

        for (int i = 0; i < wiersze; i++) 
        {
            for (int j = 0; j < kolumny; j++) 
            {
                System.out.print("Podaj element [" + i + "][" + j + "]: ");
                macierz[i][j] = scanner.nextInt();
            }
        }

        int suma = 0;
        for (int i = 0; i < wiersze; i++)
            {
            for (int j = 0; j < kolumny; j++) 
            {
                suma += macierz[i][j];
            }
        }

        System.out.println("Suma elementów macierzy: " + suma);

        scanner.close();
    }
}