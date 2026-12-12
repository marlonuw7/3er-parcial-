import java.util.TreeMap;

/**
 * Programa de prueba del tema 4.1 Árboles.
 * Compilar: javac *.java
 * Ejecutar: java mainn
 */
public class mainn {

    public static void main(String[] args) {
        
        // === 1. Construcción del ABB ===
        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();
        int[] datos = {50, 30, 70, 20, 40, 60, 80, 35, 45, 65};

        System.out.println("=== 1. Insertar ===");
        for (int d : datos) {
            arbol.insertar(d);
            System.out.print(d + " ");
        }
        System.out.println("\n\nÁrbol (girado 90°, la raíz queda a la izquierda):");
        arbol.imprimir();


        // === 2. Recorridos ===
        System.out.println("\n=== 2. Recorridos ===");
        System.out.print("Preorden   (R-I-D): "); arbol.preorden();
        System.out.print("Inorden    (I-R-D): "); arbol.inorden();
        System.out.print("Postorden  (I-D-R): "); arbol.postorden();
        System.out.print("Por niveles:        "); arbol.porNiveles();


        // === 3. Búsqueda y medidas ===
        System.out.println("\n=== 3. Búsqueda y medidas ===");
        System.out.println("¿Existe 45? " + arbol.buscar(45));
        System.out.println("¿Existe 55? " + arbol.buscar(55));
        System.out.println("Mínimo:     " + arbol.minimo());
        System.out.println("Máximo:     " + arbol.maximo());
        System.out.println("Nodos:      " + arbol.contarNodos());
        System.out.println("Hojas:      " + arbol.contarHojas());
        System.out.println("Altura:     " + arbol.altura() + " niveles");


        // === 4. Eliminación (los tres casos) ===
        System.out.println("\n=== 4. Eliminar ===");
        arbol.eliminar(45);
        System.out.print("Caso 1 - eliminar 45 (hoja):          "); arbol.inorden();
        arbol.eliminar(60);
        System.out.print("Caso 2 - eliminar 60 (un hijo):       "); arbol.inorden();
        arbol.eliminar(30);
        System.out.print("Caso 3 - eliminar 30 (dos hijos):     "); arbol.inorden();
        System.out.print("Preorden después de eliminar:         "); arbol.preorden();
        System.out.println("\nÁrbol final:");
        arbol.imprimir();


        // === 5. Aplicación: árbol de expresión ===
        System.out.println("\n=== 5. Aplicación: árbol de expresión ===");
        ArbolExpresion exp = ArbolExpresion.ejemplo();
        System.out.println("Infija   (inorden):   " + exp.infija());
        System.out.println("Prefija  (preorden):  " + exp.prefija());
        System.out.println("Postfija (postorden): " + exp.postfija());
        System.out.println("Resultado:            " + exp.evaluar());


        // === 6. Árboles en la biblioteca estándar de Java ===
        System.out.println("\n=== 6. TreeMap (árbol rojo-negro de Java) ===");
        TreeMap<Integer, String> alumnos = new TreeMap<>();
        alumnos.put(2023105, "Ana");
        alumnos.put(2023001, "Luis");
        alumnos.put(2023050, "Sofía");
        System.out.println("Ordenados por matrícula: " + alumnos);
        System.out.println("Primera matrícula:       " + alumnos.firstKey());

    } // Fin del método main
} // Fin de la clase mainn