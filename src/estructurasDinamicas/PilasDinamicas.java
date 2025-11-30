package estructurasDinamicas;

public class PilasDinamicas<T> { // LAS PILAS SE IMPLEMENTAN ENLAZADAS, POR LO QUE AL METER UN NUEVO NODO TENEMOS QUE INDICAR CUAL ES SU SIGUIENTE.
	
	private Nodo<T> top; // cada pila tiene su top es el último elemento en entrar y el primero en salir!
	
	public PilasDinamicas() {
		this.top=null; // inicializamos la pila vacía.
	}
	
	
	public Nodo<T> getTop() {
		return top;
	}


	public void setTop(Nodo<T> top) {
		this.top = top;
	}


	public boolean isEmpty(PilasDinamicas<T> pila) {
		return top==null; // si no tiene top quiere decir que no hay ningún elemento.
	}
	
	
	
	// POP: SACAR UN ELEMENTO DE LA PILA.
	
	public T pop (){ // el pop lo que hace es sacar el último elemento de la pila.
		
		if(top==null) { // si la pila está vacía que nos devuelva null, no hay nada que eliminar. 
			return null;
		}
		
		else {
			
			T elemento = top.getElemento();
			
			Nodo<T> aux= top.getSiguiente();
			
			top=aux; // cambiamos las referencias. Ahora top es el elemento siguiente. 
			return elemento;
			
		}
		
	}
	
	
	// PUSH: METER UN ELEMENTO EN LA PILA 
	
	public void push (Nodo<T> nodo, T elemento) {
		
		if(top==null) {
			nodo=top;
		}
		
		else {
			
			Nodo<T> nodoNuevo = new Nodo<T> (elemento, top); // el siguiente de mi nuevo nodo es top
			top=nodoNuevo;
			
			
		}
		
	}

	
}
