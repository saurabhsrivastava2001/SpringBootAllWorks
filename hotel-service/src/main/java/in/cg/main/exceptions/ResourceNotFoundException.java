package in.cg.main.exceptions;

public class ResourceNotFoundException extends RuntimeException{
	
	public ResourceNotFoundException() {
		super("user not found");
	}
	public ResourceNotFoundException(String m)
	{super(m);}
}
