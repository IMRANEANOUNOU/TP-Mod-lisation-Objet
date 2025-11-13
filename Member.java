import java.time.LocalDate;
import java.util.Objects;
public class Member {
	
	private final int id;
    private final String fullName;
    private final Email email;
    private final LocalDate registrationDate;

 	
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


    
}