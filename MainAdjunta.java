import java.util.Scanner;

public class MainAdjunta {
    public static void main(String[] args) {
        LogicaAdjunta logica = new LogicaAdjunta();
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Nombre del archivo para guardar la Adjunta (ej: resultado.txt): ");
        String archivoSalida = scanner.nextLine();

        double[][] matriz = logica.leerArchivo();

        if (matriz != null) {
            double[][] adjunta = logica.calcularAdjunta(matriz);
            logica.guardarArchivo(archivoSalida, adjunta);
        }
    }
}