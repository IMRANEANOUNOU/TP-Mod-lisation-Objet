import java.util.Objects;
public  class Book {
	private final Isbn isbn;
	private  String title;
	private  String author;
	private  int publicationYear;


	public Book(Isbn isbn, String title, String author, int publicationYear) {
    if (isbn == null) {
        throw new IllegalArgumentException("ISBN est null !!");
    }
    if (title == null || title.isBlank()) {
        throw new IllegalArgumentException("Title est vide !");
    }
    if (author == null || author.isBlank()) {
        throw new IllegalArgumentException("Author est vide !");
    }
    if (publicationYear <= 1 || publicationYear > 2025) {
        throw new IllegalArgumentException("Publication doivent etre entre 2 et 2025");
    }

    this.isbn = isbn;
    this.title = title;
    this.author = author;
    this.publicationYear = publicationYear;
}


	@Override
	public boolean equals(Object obj){
		if(this==obj)return true;
		if(obj == null || !(obj instanceof Book)) return false;
		Book book = (Book) obj;
		return isbn.equals(book.isbn) && 
		title.equals(book.title) && 
		author.equals(book.author) && 
		publicationYear == book.publicationYear;
	}

	@Override
	public String toString(){
		return "Isbn -> " + isbn.toString() + "\ntitle -> "+ title + "\nauthor -> " + author + "\nPublicationYear -> " + publicationYear; 
	}

	@Override
	public int hashCode(){
		return Objects.hash(isbn,title,author,publicationYear);
	}


}



// 3. Classe Book
// Attributs : isbn (Isbn), title, author, publicationYear. 
// isbn est obligatoire et l’ensemble doit être validé .
// dans le constructeur. equals/hashCode/toString à implémenter.
