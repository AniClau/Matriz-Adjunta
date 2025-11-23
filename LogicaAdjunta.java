import java.io.*;

public class LogicaAdjunta {

    private String rutaBase = "C:\\trabajosgaby\\Matriz adjunta\\";

    public double[][] leerArchivo() {
        double[][] matriz = null;
        try {
            BufferedReader br = new BufferedReader(new FileReader(rutaBase + "datos.txt"));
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
            System.out.println("Error al leer el archivo en: " + rutaBase);
        }
        return matriz;
    }

    public void guardarArchivo(String nombreArchivo, double[][] matriz) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(rutaBase + nombreArchivo));
            bw.write("Matriz Adjunta:");
            bw.newLine();
            for (double[] fila : matriz) {
                for (double val : fila) {
                    bw.write(String.format("%.2f ", val));
                }
                bw.newLine();
            }
            bw.close();
            System.out.println("Archivo guardado con exito en: " + rutaBase + nombreArchivo);
        } catch (IOException e) {
            System.out.println("Error al escribir el archivo.");
        }
    }

    public double[][] calcularAdjunta(double[][] matriz) {
        int n = matriz.length;
        double[][] adjunta = new double[n][n];

        if (n == 1) {
            adjunta[0][0] = 1;
            return adjunta;
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                double[][] cofactor = obtenerCofactor(matriz, i, j);
                int signo = ((i + j) % 2 == 0) ? 1 : -1;
                adjunta[j][i] = signo * calcularDeterminante(cofactor);
            }
        }
        return adjunta;
    }

    private double calcularDeterminante(double[][] matriz) {
        int n = matriz.length;
        if (n == 1) return matriz[0][0];

        double det = 0;
        for (int i = 0; i < n; i++) {
            double[][] cofactor = obtenerCofactor(matriz, 0, i);
            int signo = (i % 2 == 0) ? 1 : -1;
            det += signo * matriz[0][i] * calcularDeterminante(cofactor);
        }
        return det;
    }

    private double[][] obtenerCofactor(double[][] matriz, int p, int q) {
        int n = matriz.length;
        double[][] resultado = new double[n - 1][n - 1];
        int fila = 0, col = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != p && j != q) {
                    resultado[fila][col++] = matriz[i][j];
                    if (col == n - 1) {
                        col = 0;
                        fila++;
                    }
                }
            }
        }
        return resultado;
    }
}