package estructurasDinamicas;

public class MiLinkedList2 {
	
	Node primero;
	Node ultimo;
	
	public MiLinkedList2() { // inicializamos la lista vacía
		this.primero=null;
		this.ultimo=null;
	}
	
	public boolean isEmpty() { 
		return primero==null; // si no hay primero quiere decir que está vacía.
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
	
	
	public void printListForward() {
		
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
	
	
      public void printListBackward() {
		
		if (primero==null) {
			System.out.println("la lista está vacía");
			return; // evitamos recorrer todos los nodos si la lista está vacía
		}
		
		Node actual=ultimo;
		
		while(actual!=null) {
         System.out.println(actual.getValue());
         actual=actual.getPrev();
		}

	}
      
      
      public void addFirst (int value) {
    	  
    	  Node nodoNuevo = new Node(value);
    	  
    	  if(primero==null) {
    		  primero=nodoNuevo;
    		  ultimo=nodoNuevo;
    	  }
    	  
    	  else {
    		  primero.setPrev(nodoNuevo);
    		  nodoNuevo.setNext(primero);
    		  
    		  primero=nodoNuevo;
    	  }
    	  
      }
	
	
	  public void addLast(int value) {
		
		  Node nodoNuevo = new Node (value);
		  
		  if(primero==null) {
			  primero=nodoNuevo;
			  ultimo=nodoNuevo;
		  }
		  
		  else {
			  ultimo.setNext(nodoNuevo);
			  nodoNuevo.setPrev(ultimo);
			  
			  ultimo=nodoNuevo;
		  }	 
		  
	 }
	  
	  public void addAfter(Node nodo, int value) { // nodo es el nodo sobre el que queremos insertar después este nuevo valor.
		 
		  Node nodoNuevo = new Node (value);
		  
		  if(primero==null) {
			  primero=nodoNuevo;
			  ultimo=nodoNuevo;
		  }
		  nodoNuevo.setPrev(nodo);
		  nodoNuevo.setNext(nodo.getNext());
		  
		  if(nodo.getNext()!=null) { // si el nodo sobre el que queremos insertar un numero detrás no es el último.
			  nodo.getNext().setPrev(nodoNuevo);
		  }
		  else { // si el nodo era el último: 
			  ultimo=nodoNuevo; 
		  }
		  
		  nodo.setNext(nodoNuevo);
		  
	  }
	  
	  
	  public void addBefore (Node nodo, int value) { // donde nodo es el nodo que queremos insertar antes. 
		  
		  
		  Node nodoNuevo = new Node (value);
		  
		  if(primero==null) {
			  primero=nodoNuevo;
			  ultimo=nodoNuevo;
		  }
		  
		  else {
			  
			  nodoNuevo.setNext(nodo);
			  nodoNuevo.setPrev(nodo.getPrev());

			  
			  if(nodo==primero) { 
				  primero=nodoNuevo;
			  }
			  else {
				  nodo.getPrev().setNext(nodoNuevo); // esto solo en el caso de que el nodo.getPrev() no de null, es decir que no estemos insertando en la primera posición.
			  }
			  
			  nodo.setPrev(nodoNuevo); // va siempre al final porque antes hemos tenido que ultilizar las referencias del nodo antiguo.
		  }
		  
	  }
	  
	 
	  public void remove (int value) {
		 
		  if(primero==null) {
			  return; // no hay nada que eliminar
		  }
		  
		  Node actual = primero;
		  Node anterior=null;
		 
		  while(actual!=null && actual.getValue()!=value) {
		
			  // nos movemos
			  anterior=actual;
			  actual=actual.getNext(); 
			  
		  }
		  
		  if(actual==null) { // quiere decir que no ha encontrado el valor
        	  return;
          }
		  
		  if(actual==primero) {
			  primero=actual.getNext();
			  actual.setPrev(null);
		  }
		  
		  if(actual==ultimo) {
			  ultimo=actual.getPrev();
			  actual.setNext(null);
		  }
		  
		  // si hemos llegado a esta linea quiere decir que actual es el nodo que almacena el value.
		  
		  anterior.setNext(actual.getNext());
          actual.getNext().setPrev(anterior);		  
		  
          
	  }
	 
	    
}
