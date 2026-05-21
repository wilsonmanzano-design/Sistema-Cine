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

        int opcion;
        do 
        {
            limpiarPantalla();
            menuPrincipal();
            opcion = validarNumero(sc);
            
            switch (opcion) {
                case 1:
                    limpiarPantalla();
                    mostrarCartelera(peliculas, salas);
                    esperar(sc);
                    break;
                case 2:
                    limpiarPantalla();
                    System.out.print("ingrese el numero de la sala: ");
                    int numSala = validarNumero(sc);
                    mapaAsientos(peliculas, numSala, sala1, sala2, sala3);
                    esperar(sc);
                    break;
                case 3:
                    //reservar asiento
                    break;
                case 4:
                    //informacion de caja
                    break;
                case 5:
                    //modificar cartelera
                    break;
                case 6:
                    System.out.println("saliendo ");
                    break;
                default:
                    System.out.println("opcion no valida");
                    esperar(sc);
                    break;
            }
        } while (opcion != 6);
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

    public static void menuPrincipal()
    {
        System.out.println("CINE ISER");
        System.out.println("MENU PRINCIPAL");
        System.out.println("1. mostrar cartelera");
        System.out.println("2. ver mapa de asientos");
        System.out.println("3. reservar asiento");
        System.out.println("4. informacion de caja");
        System.out.println("5. modificar cartelera");
        System.out.println("6. salir del sistema");
        System.out.print("seleccione una opcion ");
    }
    
    public static void mostrarCartelera(String[] cartelera, int[] salas)
    {
        for(int i = 0; i < cartelera.length; i++)
        {
            System.out.printf("%12s","sala " + salas[i] + " " + cartelera[i]);
            System.out.println("");
        }
    }

    public static void imprimirSalas(String[][] sala)
    {
        System.out.printf("%12s","");
        for(int i = 0; i < sala[0].length; i++)
        {
            System.out.printf("%12s","C" + (i+1));
        }
        
        System.out.println();
        for(int i = 0; i < sala.length;i++)
        {
            System.out.printf("%12s","F" + (i+1) + " ");
            for (int j = 0; j < sala[i].length; j++)
            {
                System.out.printf("%12s", sala[i][j]);
            }
            System.out.println();
        }
        System.out.println();
        System.out.println("F: fila - C: columna");
    }

    public static void mapaAsientos(String[] cartelera, int numSala, String[][] sala1, String[][] sala2, String[][] sala3)
    {
        numSala--;
        switch (numSala) {
            case 0:
                System.out.println("pelicula: " + cartelera[numSala]);
                imprimirSalas(sala1);
                break;
            case 1:
                System.out.println("pelicula: " + cartelera[numSala]);
                imprimirSalas(sala2);
            case 2:
                System.out.println("pelicula: " + cartelera[numSala]);
                imprimirSalas(sala3);
                break;
            default:
                System.out.println("sala no existente");
                break;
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
