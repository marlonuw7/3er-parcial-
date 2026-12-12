public class main {

    public static void main(String[] args) {
        String[] vertices = {"A", "B", "C", "D", "E", "F"};
        String[][] aristas = {
            {"A", "B"}, {"A", "C"}, {"A", "D"}, {"B", "D"}, {"C", "D"},
            {"C", "E"}, {"D", "F"}, {"E", "F"}

        };

        System.out.println("=== 1. Matriz de adyacencia ===");
        GrafoMatriz gm = new GrafoMatriz(vertices, false);
        for (String[] a : aristas) gm.agregarArista(a[0], a[1]);
        gm.imprimir();
        System.out.println("¿Existe A-D? " + gm.existeArista("A", "D"));
        System.out.println("¿Existe C-E? " + gm.existeArista("C", "E"));

        System.out.println("\n=== 2. Matriz de adyacencia ===");
        Grafo g = new Grafo();
        for (String v : vertices) g.agregarVertice(v);
        for (String[] a : aristas) g.agregarArista(a[0], a[1]);
        g.imprimir();
        System.out.println("Vertices: " + g.numVertices() + " Aristas:" + g.numAristas());

        System.out.println("\n=== 3. Grados ===");
        int suma = 0;
        for (String v : vertices) {
            System.out.println("Grado de " + v + ": " + g.grado(v) + "    ");
            suma += g.grado(v);

        }
        System.out.println("\nSuma de grados: " + suma + " =2 x " + g.numAristas() + "aristas");

        System.out.println("\n=== 4. Recorridos desde A ===");
        System.out.println("Anchura  (BFS): " + g.bfs("A"));
        System.out.println("Profundidad (DFS): " + g.dfs("A"));

        System.out.println("\n=== 5. Camino mas corto ===");
        System.out.println("A -> F: " + g.caminoMasCorto("A", "F"));

        System.out.println("\n=== 6. Eliminar la arista B-D ===");
        g.eliminarArista("B", "D");
        g.imprimir();
        System.out.println("Anchura  (BFS): " + g.bfs("A"));
        System.out.println("A -> F: " + g.caminoMasCorto("A", "F"));

        System.out.println("\n=== 7. Grafo dirigido (prerrequisitos, ejemplo ilustrativo) ===");
        String[] materias = {"FP", "POO", "ED", "BD"};
        GrafoMatriz serie = new GrafoMatriz(materias,  true);
        serie.agregarArista("FP", "POO");
        serie.agregarArista("POO", "ED");
        serie.agregarArista("FP", "ED");
        serie.agregarArista("ED", "BD");
        serie.imprimir();
        System.out.println("ED: grado de entrada = " + serie.GradoEntrada("ED")
                + ", grado de salida = " + serie.gradoSalida("ED"));


    }
    
}
