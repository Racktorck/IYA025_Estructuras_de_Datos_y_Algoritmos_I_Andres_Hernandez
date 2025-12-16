import java.util.Arrays;

public class OrdenamientoBurbuja {
    public static void main(String[] args) {
        // 1. Vector de entrada desordenado
        int[] numeros = {5, 1, 8, 7, 6, 2};

        System.out.println("Vector original: " + Arrays.toString(numeros));

        // 2. Llamada al método de ordenamiento
        burbuja(numeros);

        // 3. Resultado final
        System.out.println("Vector ordenado: " + Arrays.toString(numeros));
    }

    // Método que implementa la lógica del Bubble Sort
    public static void burbuja(int[] arreglo) {
        int n = arreglo.length;
        boolean intercambiado;

        // Bucle externo: Controla el número de pasadas
        for (int i = 0; i < n - 1; i++) {
            intercambiado = false;

            // Bucle interno: Compara elementos adyacentes
            // El "- i" es una optimización: los últimos 'i' elementos ya están ordenados
            for (int j = 0; j < n - 1 - i; j++) {
                
                // Si el elemento actual es mayor que el siguiente, intercambiamos
                if (arreglo[j] > arreglo[j + 1]) {
                    int temporal = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temporal;
                    
                    intercambiado = true; // Marcamos que hubo un cambio
                }
            }

            // Si no hubo intercambios en esta pasada, el arreglo ya está ordenado
            if (!intercambiado) break;
        }
    }
}