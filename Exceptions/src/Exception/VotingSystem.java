package Exception;

public class VotingSystem {
	public static void vote(int age) throws InvalidAgeException {
		if(age <18) {
			throw new InvalidAgeException("Not Eligible to vote");
		}
		else {
			System.out.println("Eligible");
		}
	}

	public static void main(String[] args)  {
		try {
			vote(12);
		} catch (InvalidAgeException e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
		}
		// TODO Auto-generated method stub

	}

}
