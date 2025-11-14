public final class Email {
	private final String email;

	public Email(String email){
		if(!validEmail(email)){
			throw new IllegalArgumentException("Invalid email !");
		}
		this.email = email;
	}

	private boolean validEmail(String email){
		return email!= null && email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
	}


	public String getEmail(){
		return email;
	}

	@Override
	public String toString(){
		return email;
	}

	@Override
	public boolean equals(Object obj){
		if(obj == null || !(obj instanceof Email)) return false;
		Email other = (Email) obj;
		return this.email.equals(other.email);
	}
	
	@Override
	public int hashCode(){
		return email.hashCode();
	}
}