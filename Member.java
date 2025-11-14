import java.time.LocalDate;
import java.util.Objects;
public  class Member {
	
	private  final int id;
    private  String fullName;
    private  final Email email;
    private  final LocalDate registrationDate;

 	
 	public Member(int id, String fullName, Email email, LocalDate registrationDate) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID doit etre positive");
        }
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("le nom est vide !");
        }
        if (email == null) {
            throw new IllegalArgumentException("l'email est vide !");
        }
        if (registrationDate == null) {
            throw new IllegalArgumentException("Registration date est null");
        }

        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.registrationDate = registrationDate;
    }


    @Override
    public boolean equals(Object obj){
        if(this==obj)return true;
        if(obj == null || !(obj instanceof Member)) return false;
        Member m = (Member) obj;
        return id == m.id && 
        fullName.equals(m.fullName) && 
        email.equals(m.email) && 
        registrationDate.isEqual(m.registrationDate);
    }

    @Override
    public String toString(){
        return "Identifiant -> " + id +
        "\nfullName -> "+ fullName +
        "\nemail -> " + email.toString() +
        "\nPublicationYear -> " + registrationDate;
    }

    @Override
    public int hashCode(){
        return Objects.hash(id,fullName,email,registrationDate);
    }
}



// 4. Classe Member
// Attributs : id, fullName, email (Email), registrationDate.
// Tous les champs doivent être validés dans le constructeur. Implanter equals/hashCode/toString.