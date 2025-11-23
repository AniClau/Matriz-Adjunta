import java.io.*;

public class LogicaAdjunta {

    public double[][] leerArchivo(String nombreArchivo) {
        double[][] matriz = null;
        try {
            BufferedReader br = new BufferedReader(new FileReader(nombreArchivo));
            String linea = br.readLine();

            if (linea != null) {
                int n = Integer.parseInt(linea.trim());
                matriz = new double[n][n];

                for (int i = 0; i < n; i++) {
                    String[] partes = br.readLine().trim().split("\\s+");
                    for (int j = 0; j < n; j++) {
                        matriz[i][j] = Double.parseDouble(partes[j]);
                    }
                }
            }
            br.close();
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error al leer el archivo.");
        }
        return matriz;
    }
}