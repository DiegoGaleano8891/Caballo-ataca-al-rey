import java.util.Scanner;

public class CaballoAtacaAlRey{

    public static void main() {

        try (Scanner scanner = new Scanner(System.in)) {

            // Pedir las posiciones al usuario
            System.out.println("=== VERIFICAR ATAQUE DE CABALLO ===");

            System.out.print("Ingrese la fila del caballo (1-8): ");
            int filaCaballo = scanner.nextInt();

            System.out.print("Ingrese la columna del caballo (1-8): ");
            int colCaballo = scanner.nextInt();

            System.out.print("Ingrese la fila del rey (1-8): ");
            int filaRey = scanner.nextInt();

            System.out.print("Ingrese la columna del rey (1-8): ");
            int colRey = scanner.nextInt();

            // verificar si el caballo ataca al rey
            boolean ataca = caballoAtacaRey(filaCaballo, colCaballo, filaRey, colRey);

            // Mostrar resultado
            System.out.println("\nResultado:");
            System.out.println("Caballo en posición: (" + filaCaballo + ", " + colCaballo + ")");
            System.out.println("Rey en posición: (" + filaRey + ", " + colRey + ")");

            if (ataca) {
                System.out.println("¡El caballo ATACA al rey!");
            } else {
                System.out.println("El caballo NO ataca al rey.");
            }
        }
    }

    // Literal a: metodo que decide si el caballo ataca al rey
    public static boolean caballoAtacaRey(int filaCaballo, int colCaballo, int filaRey, int colRey) {
        // Verificar si las posiciones están dentro del tablero (1-8)
        if (filaCaballo < 1 || filaCaballo > 8 || colCaballo < 1 || colCaballo > 8 ||
                filaRey < 1 || filaRey > 8 || colRey < 1 || colRey > 8) {
            return false;
        }

        // Calcular las diferencias absolutas entre las posiciones
        int diffFila = Math.abs(filaCaballo - filaRey);
        int diffCol = Math.abs(colCaballo - colRey);

        // El caballo ataca si se mueve en forma de L: (2,1) o (1,2)
        return (diffFila == 2 && diffCol == 1) || (diffFila == 1 && diffCol == 2);
    }
}
