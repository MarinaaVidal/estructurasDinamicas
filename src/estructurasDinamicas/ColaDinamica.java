package estructurasDinamicas;

public class ColaDinamica<T> {

	Nodo<T> primero;
	Nodo<T> ultimo;
	private int size;

	
	public ColaDinamica() { // inicializamos nuestra cola vacía
		primero=null;
		ultimo=null;
	}
	
	public boolean isEmpty() {
		return primero==null; // si el primero es null quiere decir que no hay ningún elemento y que por tanto está vacía.
	}
	
	public T primero() {
		if(isEmpty()) {
			return null;
		}
		return primero.getElemento();
	}
	
	public int getSize() {
		return size;
	}
	
	
	// añadir un elemento a la cola
	
	public void enqueue(T elemento) {
		
		if(isEmpty()) {
			// si la cola está vacía se introduce un elemento y tanto el primero como el último serán el mismo!
			Nodo <T> nuevoNodo = new Nodo<T>(elemento,null);
			primero=nuevoNodo;
			ultimo=nuevoNodo;
		}
				
		else { // si no está vacía
			
			    Nodo <T> nuevoNodo = new Nodo<T>(elemento,null);
				ultimo.setSiguiente(nuevoNodo);
			    ultimo=nuevoNodo;
		}
	
	}
				
	
	// quitar un elemento de la cola: (se quita siempre el primero)
	
	public T dequeue () {
		
		if(isEmpty()) {
			return null; // no nos devuelve nada porque la cola está vacía.
		}
		
		else {
			
			T elemento=primero.getElemento();	

			if(getSize()==1) { // si solo hay un elemento en la cola al sacarlo se queda vacía.
				primero=null;
				ultimo=null;
				return elemento;
			}
			
			else {
			
			Nodo <T> aux = primero.getSiguiente();
			
			primero=aux;
			
			return elemento;
		}
		}
		
	}
	
}
