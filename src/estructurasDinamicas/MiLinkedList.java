package estructurasDinamicas;

public class MiLinkedList {

	Node primero;
	Node ultimo;
	
	public MiLinkedList() { // inicializamos la lista vacía
		this.primero=null;
		this.ultimo=null;
	}
	
	public boolean isEmpty() { 
		return primero==null; // si no hay primero quiere decir que está vacía.
	}
	
	// añadimos un nodo al final de la lista

	public void add(int valor) {
		
		Node nodoNuevo = new Node(valor);
		
		if(primero==null) {
			primero=nodoNuevo;
			ultimo=nodoNuevo; // importante para que no de NullPointerException.
		
		}
		

		else{
			ultimo.setNext(nodoNuevo);
			ultimo=nodoNuevo;	
			
		}		
		
	}
	
	// añadimos un valor a partir de un nodo. 
	
	public void add(Node nodoNuevo) {
		
		if(primero==null) {
			primero=nodoNuevo;
			ultimo=nodoNuevo;
		}
		
		else {
			ultimo.setNext(nodoNuevo);
			ultimo=nodoNuevo;
		}
	}

	
	// añadimos un nodo al inicio de la lista
	
	public void addFirst (int valor) {
		
		Node nodoNuevo = new Node (valor);
		
		if(primero==null) {
			primero=nodoNuevo;
			ultimo=nodoNuevo; // importante para que no de NullPointerException.
		}
		
		nodoNuevo.setNext(primero);
        primero = nodoNuevo;
        
	}
	
	public void remove(int valor) {
		
     Node actual=primero;
     Node anterior=null;
     
     //si la lista está vacía termina el método
     
     if(primero==null) {
    	 return;
     }
     
     if (primero.getValue()==valor) {
    	    primero = primero.getNext();
    	    return;
    	}
     
    
     
     while (actual != null && actual.getValue()!=valor) { // añadiendo la condicion de: actual != null nos aseguramos de que el bucle no se ejecute infinitamente por mucho que no se encuentre el valor. 
    	
    	 anterior=actual;
    	 actual=actual.getNext();
    	 
     }
     
     // en caso de que el que se elimine sea el ultimo hay que cambiar tmb las referencias.
   
     if (actual==ultimo) {
      ultimo=anterior;
      
     }
     
     if(actual==null) { // si no se ha encontrado el valor
    	 return;
     }
     
     anterior.setNext(actual.getNext());
     
	}
	
	
	public Node get (int index) { // queremos el objeto que está en una posición específica
		
		int contador=0;
		
		if(primero==null) {
			return null; // si la lista está vacía
		}
		
		
		Node actual = primero;
		
		while(actual!=null && contador!=index) { // con la condición actual!=null nos aseguramos de que no nos pasamos del numero de elementos de la lista. 
			
			actual=actual.getNext();
			contador++;
			
		}
		
		return actual;
	}
	
	
	public int size() {
		
		int contador=0;
		
       Node actual = primero;
	 	
		while(actual!=null) {
			actual=actual.getNext();
			contador++;
		}
		
		return contador;
	}
	
	
	
	public boolean contains(int valor) {
		
		Node actual = primero;
		
		if(primero==null) { //si la lista está vacía que devuelva directamente false.
			return false;
		}
		
		while(actual!=null) { // sale del bucle cuando ha terminado de recorrer toda la lista. 
		     
			if(actual.getValue()==valor) { // si encuentra el valor devuelve true;
				return true;
			}
				
			actual=actual.getNext();
		}
		
		return false; // si llega a esta linea implica que no ha encontrado el valor y por tanto devuelve false
	}
	
	
	public void printList() {
		
		if (primero==null) {
			System.out.println("la lista está vacía");
			return; // evitamos recorrer todos los nodos si la lista está vacía
		}
		
		Node actual=primero;
		
		while(actual!=null) {
         System.out.println(actual.getValue());
         actual=actual.getNext();
		}

	}
	
	
	
}
