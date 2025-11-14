import java.util.*;
public  class Library {
	private final Book[] livres;
	private final Member[] members;
	private final Loan[] loans;



	private int bookCounter = 0;
	private int memberCounter = 0;
	private int loanCounter = 0;



	public Library(int maxBooks ,int maxMembers ,int maxLoans){
		this.livres = new Book[maxBooks];
		this.members = new Member[maxMembers];
		this.loans = new Loan[maxLoans];
	}
	public void addBook(Book b){
		if(bookCounter<livres.length){
			livres[bookCounter++] = b;
		}else{
			throw new IllegalStateException("The Library is full for books !");
		}
	}

	
	public void registerMember(Member m){
		if(memberCounter<members.length){
			members[memberCounter++] = m;
		}else{
			throw new IllegalStateException("The Library is full for members !");
		}
	}

	
	public void loanBook(Loan l){
		if(loanCounter<loans.length){
			loans[loanCounter++] = l;
		}else{
			throw new IllegalStateException("The Library is full for loans !");
		}
	}
	



	public  Loan[] getCurrentLoans(){
		Loan[] res = new Loan[loanCounter];
		int j = 0;
		for(int i=0;i<loans.length;i++){
			if(loans[i].getStatus() == LoanStatus.ONGOING || loans[i].getStatus() == LoanStatus.LATE){
				res[j++] = loans[i];
			}
		}
		return Arrays.copyOf(res,j);
	}

	public Book[] getBooks() {
    Book[] res = new Book[bookCounter];
    for (int i = 0; i < bookCounter; i++) {
        res[i] = livres[i];
    }
    return Arrays.copyOf(res, bookCounter);
}

public Member[] getMembers() {
    Member[] res = new Member[memberCounter];
    for (int i = 0; i < memberCounter; i++) {
        res[i] = members[i];
    }
    return Arrays.copyOf(res, memberCounter);
}

}