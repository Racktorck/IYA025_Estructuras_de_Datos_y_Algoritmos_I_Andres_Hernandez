public class ProcesadorCadena {
    
    public String procesarCadena(String texto) {
        // Paso 1: Convertir la cadena a array de caracteres
        char[] caracteresOriginales = texto.toCharArray();
        
        // Paso 2: Contar cuántas 'i' hay para crear un array del tamaño correcto
        int contador = 0;
        for (char c : caracteresOriginales) {
            if (c != 'i') {
                contador++;
            }
        }
        
        // Paso 3: Crear nuevo array sin las 'i'
        char[] caracteresSinI = new char[contador];
        int indice = 0;
        
        for (char c : caracteresOriginales) {
            if (c != 'i') {
                caracteresSinI[indice] = c;
                indice++;
            }
        }
        
        // Paso 4: Convertir array a cadena y retornar
        return new String(caracteresSinI);
    }
    
    // Método main para ejecutar el programa
    public static void main(String[] args) {
        ProcesadorCadena procesador = new ProcesadorCadena();
        
        // Cadena original
        String textoOriginal = "Este es mi primer ejercicio";
        System.out.println("Cadena original: " + textoOriginal);
        
        // Procesar la cadena
        String resultado = procesador.procesarCadena(textoOriginal);
        System.out.println("Cadena sin 'i': " + resultado);
    }
}