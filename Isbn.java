public final class Isbn {//identifiant d'un livre(isbn)
	
	private final String isbn;

	public Isbn(String isbn){
		if(!isValide(isbn)){
			throw new IllegalArgumentException("Invalide isbn !");
		}
		this.isbn = isbn;
	}

	public boolean isValide(String isbn){
		return isbn != null && isbn.matches("^(?=(?:\\D*\\d){10}(?:(?:\\D*\\d){3})?$)[\\d-]+$");
	}


	public String getIsbn(){
		return isbn;
	}

	@Override
	public String toString(){
		return isbn;
	}

	@Override
	public boolean equals(Object obj){
		if(obj == null || !(obj instanceof Isbn)) return false;
		Isbn NewIsbn = (Isbn) obj;
		return isbn.equals(NewIsbn.isbn);
	}
	
	@Override
	public int hashCode(){
		return isbn.hashCode();
	}
}