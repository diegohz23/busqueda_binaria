import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class busquedabinaria {

    private Scanner reader = new Scanner(System.in);

    // leer archivo,arreglo de enteros
    public int[] fileToIntArray(String fileName){
        int[] array = null;
        int i = 0;
        try{
            int totalLines = countFileLines(fileName);
            array = new int[totalLines];

            File file = new File("C:\\archivos\\" + fileName);
            BufferedReader br = new BufferedReader(new FileReader(file));
            String linea;

            while ((linea = br.readLine()) != null){
                array[i++] = Integer.parseInt(linea.trim());
            }
            br.close();
        } catch(Exception e){
            System.out.println("Error al leer archivo: " + e);
        }
        return array;
    }

    // contar líneas del archivo
    public int countFileLines(String fileName){
        int count = 0;
        try{
            File file = new File("C:\\archivos\\" + fileName);
            BufferedReader br = new BufferedReader(new FileReader(file));
            while(br.readLine() != null){
                count++;
            }
            br.close();
        } catch(Exception e){
            System.out.println("Error al contar líneas: " + e);
        }
        return count;
    }

    // guardar resultado en archivo
    public void writeToFile(String fileName, String contenido){
        try{
            FileWriter fw = new FileWriter("C:\\archivos\\" + fileName);
            PrintWriter pw = new PrintWriter(fw);
            pw.print(contenido);
            pw.close();
        } catch(Exception e){
            System.out.println("Error al crear archivo: " + e);
        }
    }

    // ordenamiento burbuja
    public void ordenar(int[] arr){
        for (int i = 0; i < arr.length - 1; i++)
            for (int j = 0; j < arr.length - 1; j++)
                if (arr[j] > arr[j + 1]){
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
    }

    // búsqueda binaria
    public int busquedaBinaria(int[] arr, int buscado){
        int inicio = 0, fin = arr.length - 1;
        while(inicio <= fin){
            int mid = (inicio + fin) / 2;
            if(arr[mid] == buscado)
                return mid;
            else if(arr[mid] < buscado)
                inicio = mid + 1;
            else
                fin = mid - 1;
        }
        return -1;
    }

    public void ejecutarBusqueda(){
        try {
            System.out.print("Nombre del archivo con datos: ");
            String archivoEntrada = reader.nextLine();

            int[] datos = fileToIntArray(archivoEntrada);
            ordenar(datos);

            System.out.println("\n📌 DATOS ORDENADOS:");
            for(int n : datos)
                System.out.print(n + " ");
            System.out.println("\n");

            System.out.print("Número a buscar: ");
            int buscado = reader.nextInt();
            reader.nextLine(); // limpiar buffer

            int respuesta = busquedaBinaria(datos, buscado);

            String salida;
            if(respuesta != -1)
                salida = "Número encontrado en la posición: " + respuesta;
            else
                salida = "El número NO se encontró en el archivo.";

            System.out.println("\n RESULTADO:");
            System.out.println(salida);

            System.out.print("\nNombre del archivo para guardar el resultado: ");
            String archivoSalida = reader.nextLine();
            writeToFile(archivoSalida, salida);

            System.out.println("\nResultado guardado en: " + archivoSalida);

        } catch(Exception e){
            System.out.println("Error: " + e);
        }
    }
    public static void main(String[] args) {
        busquedabinaria b = new busquedabinaria();
        b.ejecutarBusqueda();
    }
}
