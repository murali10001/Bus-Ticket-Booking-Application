package pac_1;



import java.util.Scanner;

public class busdemo {
	public static void main(String args[]) {
		
		try {		
				busDAO busdao=new busDAO();
				busdao.displayBusInfo();
				
				Scanner scan=new Scanner(System.in);
				int userop=1; 
				
				
				while(userop==1) {
					System.out.print("Enter 1 to book 2 to exit : ");
					userop=scan.nextInt();
					if(userop==1) {
						Booking booking= new Booking();
						if(booking.isAvailable()) {
							BookingDAO bookingdao=new BookingDAO();
							bookingdao.addBooking(booking);
							System.out.println("Your booking confirmed");
							ticket t=new ticket();
							 
							 
						}
						else {
							System.out.println("Sorry bus is Full try another bus or date");
						}
					}
					else {System.out.println("Thank  you for visiting us ");}
				}
				
		}catch (Exception e) {
			// TODO: handle exception
			System.out.println(e);
		}	
	}
}
