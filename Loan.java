import java.time.LocalDate;
import java.util.Objects;

public  class Loan {
	
	private  final Book book;
    private  final Member member;
    private  final LocalDate loanDate;
    private  final LocalDate dueDate;
    private  LoanStatus status ;


 	
 	public Loan(Book book , Member member , LocalDate loanDate , LocalDate dueDate , LoanStatus status){
 		if(book == null){
 			throw new IllegalArgumentException("Empty Book !");
 		}
 		if(member == null){
 			throw new IllegalArgumentException("Membre vide !");
 		}

 		if(loanDate == null || dueDate == null || dueDate.isBefore(loanDate)){
 			throw new IllegalArgumentException("Invalide Date !");
 		}


 		if(status == null){
 			throw new IllegalArgumentException("Empty Status !");
 		}

 		this.book = book;
 		this.member = member;
 		this.loanDate = loanDate;
 		this.dueDate = dueDate;
 		this.status = LoanStatus.ONGOING;
    }

    public boolean enRetard(){
    	return status==LoanStatus.ONGOING && LocalDate.now().isAfter(dueDate);
    }


    public LoanStatus getStatus() {
    return status;
}

public Book getBook() {
    return book;
}

public Member getMember() {
    return member;
}

public LocalDate getLoanDate() {
    return loanDate;
}

public LocalDate getDueDate() {
    return dueDate;
}

    // @Override
    // public boolean equals(Object obj){
    //     if(this==obj)return true;

    //     Member m = (Book) obj;
    //     return id.equals(m.id) && 
    //     fullName.equals(m.fullName) && 
    //     email.equals(m.email) && 
    //     publicationYear.isEqual(m.publicationYear);
    // }

    // @Override
    // public String toString(){
    //     return "Identifiant -> " + id +
    //     "\nfullName -> "+ fullName +
    //     "\nemail -> " + email.toString() +
    //     "\nPublicationYear -> " + registrationDate;
    // }

    // @Override
    // public int hashCode(){
    //     return Objects.hashCode(id,fullName,email,registrationDate);
    // }
}