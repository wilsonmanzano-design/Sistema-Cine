import java.util.Scanner;
import java.util.Arrays;
public class SistemaCine 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        
        double precioUnitario = 15000;
        
        String[] peliculas = {"Avengers: Secret Wars", "Super Mario Bros 2", "Dune 3"};
        int[] salas = {1,2,3};

        String[][] sala1 = new String[4][4];
        String[][] sala2 = new String[3][4];
        String[][] sala3 = new String[3][2];

        double[] totalVentas = new double[salas.length];

        inicializar(sala1);
        inicializar(sala2);
        inicializar(sala3);

    }
    
    public static void inicializar (String[][] matrizSala)
    {
        for (int i = 0; i < matrizSala.length;i++)
        {
            Arrays.fill(matrizSala[i], "L");
        }
    }

    public static int validarNumero(Scanner sc)
    {
        while (true) {
            try 
            {
            return Integer.parseInt(sc.nextLine());
            } 
            catch (NumberFormatException e) 
            {
                System.out.println("valor invalido, ingrese de nuevo: ");
            }
        }
    }

    public static void limpiarPantalla() 
    {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void esperar(Scanner sc) 
    {
        System.out.println("presione enter para continuar...");
        sc.nextLine();
    }

}
