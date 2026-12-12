import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

public class ListaSimple<T> implements Iterable<T> {
    private Nodo<T> cabeza;
    private Nodo<T> cola;
    private int tamano;

    public boolean estaVacia() { return cabeza == null; }
    public int tamaño() { return tamano; }

    public void insertarInicio(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
        if (cola == null) cola = nuevo; 
        tamano++;
    }

    public void insertarFinal (T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (estaVacia()) {
            cabeza = cola = nuevo;
        }else {
            cola.siguiente = nuevo;
            cola = nuevo;
        }
        tamano++;
    }
    public void insertarEn(int pos, T datos) {
        if (pos < 0 || pos > tamano)
            throw new IndexOutOfBoundsException("Posicion invalida: " + pos);
        if (pos == 0 )      {insertarInicio(datos); return;}
        if (pos == tamano)  {insertarFinal(datos); return;}
        
        Nodo<T> anterior = nodoEn(pos - 1);
        Nodo<T> nuevo = new Nodo<>(datos);
        nuevo.siguiente = anterior.siguiente;
        anterior.siguiente = nuevo;
        tamano++;
    }

    public T eliminarInicio(){
        if (estaVacia()) throw new NoSuchElementException("Lista vacia");
        T dato = cabeza.dato;
        cabeza = cabeza.siguiente;
        if (cabeza == null) cola = null;
        tamano--;
        return dato;
    }

    public T eliminarFinal(){
        if (estaVacia()) throw new NoSuchElementException("Lista vacia");
        if (tamano == 1) return eliminarInicio();

        Nodo<T> penultimo = nodoEn(tamano - 2);
        T dato = cola.dato;
        penultimo.siguiente = null;
        cola = penultimo; 
        tamano--;
        return dato;
    }

    public boolean eliminar(T dato){
        if (estaVacia()) return false;
        if (Objects.equals(cabeza.dato, dato)) {
            eliminarInicio();
            return true;
        }

        Nodo<T> anterior = cabeza;
        while (anterior.siguiente != null
               && !Objects.equals(anterior.siguiente.dato, dato)) {
            anterior = anterior.siguiente;
        }
        if (anterior.siguiente == null) return false;

        if (anterior.siguiente == cola) cola = anterior;
        anterior.siguiente = anterior.siguiente.siguiente;
        tamano--;
        return true;
    }

    public T obtener(int pos){
        if (pos < 0 || pos >= tamano)
            throw new IndexOutOfBoundsException("posicion invalida" + pos);
        return nodoEn(pos).dato;
    }

    public int indice(T dato){
        int i = 0;
        for (Nodo<T> n = cabeza; n != null; n = n.siguiente) {
            if (Objects.equals(n.dato, dato)) return i;
            i++;
        }
        return -1;
    }

    public boolean contiene(T dato) {return indice(dato) != -1; }
    
    public void invertir(){
        if (estaVacia()) return;
        Nodo<T> anterior = null, actual = cabeza;
        cola = cabeza;
        while (actual != null){
            Nodo<T> siguiente = actual.siguiente;
            actual.siguiente = anterior;
            anterior = actual;
            actual = siguiente;
        }
        cabeza = anterior;
        
    }
    private Nodo<T> nodoEn(int pos){
        Nodo<T> n = cabeza;
        for (int i = 0; i < pos; i++) n = n.siguiente;
        return n;
    }

    @Override
    public Iterator<T> iterator(){
        return new Iterator<T>() {
            private Nodo<T> actual = cabeza;
            public boolean hasNext() {return actual != null;}
            public T next () {
                if (actual == null) throw new NoSuchElementException();
                T dato = actual.dato;
                actual = actual.siguiente;
                return dato;
            }
        };
    }

    @Override
    public String toString (){
        StringBuilder sb = new StringBuilder();
        for (T dato : this) sb.append(dato) . append(" -> ");
        return sb.append ("null").toString();
    }

    public static void main (String[] args) {
        ListaSimple<Integer> lista = new ListaSimple<>();
        lista.insertarFinal(20);
        lista.insertarFinal(30);
        lista.insertarFinal(10);
        lista.insertarEn(2, 25);
        System.out.println(lista);

        lista.eliminar(20);
        lista.eliminarFinal();
        System.out.println(lista);

        lista.invertir();
        System.out.println(lista);
        System.out.println(lista.indice(10));
        System.out.println(lista.contiene(99));
        System.out.println(lista.tamaño());

        lista.eliminarInicio();
        lista.eliminarFinal();
        System.out.println(lista.estaVacia());
        lista.insertarFinal(7);
        System.out.println(lista);

        ListaSimple<String> nombres = new ListaSimple<>();
        nombres.insertarFinal("Ana");
        nombres.insertarFinal("Luis");
        for (String n : nombres) System.out.println(n);

        try{
            nombres.obtener(5);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        }

    }

    class Nodo<T> {
        T dato;
        Nodo<T> siguiente;

        Nodo(T dato) {
            this.dato = dato;
            this.siguiente = null;
        }
    }
}