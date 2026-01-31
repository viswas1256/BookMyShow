package Custom_exceptions;
import java.util.Scanner;

public class Custom_login_exception {

	public static void main(String[] args) {
		String username="viswas";
		int password=4321;
		Scanner sc=new Scanner(System.in);
		int count=1;

		try {
			while(count<=3) {
				System.out.println("enter username");
				String user=sc.nextLine();
				System.out.println("enter password");
				int pass=sc.nextInt();
				if(user.contains(username) && pass==password) {
					System.out.println("LOGIN SUCCESSFULL");
					System.out.println("-----------------------");
					break;
				}
				else if(count==3) {
					throw new LoginBlockedException("ACCOUNT BLOCKED");
				}
				else {
					System.out.println("WRONG USERNAME OR PASSWORD PLS TRY AGAIN");
				}
				count++;
			
			}
			
		}catch(LoginBlockedException e) {
			System.err.println(e.getMessage());
		}
		finally {
			sc.close();
		}
	
	}

}
class LoginBlockedException extends Exception{
	LoginBlockedException(String s){
		super(s);
		
	}
}
