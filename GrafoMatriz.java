public class GrafoMatriz {
    
    private final String[] nombres;
    private final int[][] matriz;
    private final boolean dirigido;
    private int i;

    public GrafoMatriz(String[] nombres, boolean dirigido) {
        this.nombres = nombres;
        this.dirigido = dirigido;
        this.matriz = new int[nombres.length][nombres.length];
    }

    private int indice(String v) {
        for (int i = 0; i < nombres.length; i++) {
            if (nombres[i].equals(v)) return i;
            
        }
        throw new IllegalArgumentException("No existe el vertice " + v);

        
    }
    public void agregarArista(String a, String b) {
        int i = indice(a) , j = indice(b);
        matriz[i][j] = 1;
        if (!dirigido) matriz[j][i] = 1;
        
    }
    public void eliminarArista(String a, String b) {
        int i = indice(a) , j = indice(b);
        matriz[i][j] = 0;
        if (!dirigido) matriz[j][i] = 0;

    }
    public boolean existeArista(String a, String b) {
        return matriz[indice(a)][indice(b)] == 1;
    }
    public int gradoSalida(String v) {
        int i = indice(v), suma = 0;
        for (int j = 0; j < nombres.length; j++) {
            suma += matriz[i][j];
        }
        return suma;
    }

    public void imprimir() {
        System.out.printf(" %-5s", nombres[i]);
        for (String v : nombres) System.out.printf(" %-5s", v);
        System.out.println();
        for (int i = 0; i < nombres.length; i++) {
            System.out.printf(" %-5s", nombres[i]);
            for (int j = 0; j < nombres.length; j++) {
                System.out.printf(" %-5d", matriz[i][j]);
            }
            System.out.println();
            
        }
    }
}
