import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Programa para conevrtir a numeros romanos");

        // Declarar e instanciar el objeto para lectura de variables
        Scanner sc = new Scanner(System.in);

        // leer datos de entrada
        System.out.print("Número a convertir?");
        int numeroArabigo = sc.nextInt();

        // proceso
        // validar el rango de entrada válido
        if (numeroArabigo > 0 && numeroArabigo < 4000) {
            String numeroRomano = "";
            // declarar los arreglos con los digitos romanos y sus respectivos valores
            // arabigos
            String[] digitosRomanos = { "M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I" };
            int[] valoresArabigos = { 1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1 };

            while (numeroArabigo > 0) {
                int posicion = 0;
                while (numeroArabigo < valoresArabigos[posicion]) {
                    posicion++;
                }
                numeroRomano += digitosRomanos[posicion];
                numeroArabigo -= valoresArabigos[posicion];
            }

            //mostrar resultados
            System.out.println("El numero romano es: " + numeroRomano);
        } else {
            System.out.println("Debe digitar un numero positivo hasta 3999");

        }

    }
}
