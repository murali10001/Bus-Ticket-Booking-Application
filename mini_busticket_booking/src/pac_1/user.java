package pac_1;

import java.sql.SQLException;
import java.util.Scanner;

public class user {
    int user_id;
	String Name;
	String email;
	long phone_num;
	user() throws SQLException{
		Scanner scan = new Scanner(System.in);
		
		System.out.println("\nEnter your User ID : ");
		user_id=scan.nextInt();
		
		System.out.print("\nEnter passenger name : ");
		 Name = scan.next();
		System.out.print("\n Enter passenger E-mail :");
		 email = scan.next();
		System.out.print("\nEnter Phone number : ");
		 phone_num =scan.nextLong();
		 userDAO udao=new userDAO();
		 udao.Userinfo(this);
	}
	
	
}
