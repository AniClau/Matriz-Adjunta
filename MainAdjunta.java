import java.util.Scanner;

public class MainAdjunta {
    public static void main(String[] args) {
        LogicaAdjunta logica = new LogicaAdjunta();
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Nombre del archivo para guardar resultados: ");
        String archivoSalida = scanner.nextLine();

        double[][] matriz = logica.leerArchivo("datos.txt");

        if (matriz != null) {
            System.out.println("Matriz cargada correctamente en memoria.");
        }
    }
}