package rooms;

import java.util.Scanner;
import java.util.Locale;

public class program {

	public static void main(String[] args) {
		
      Locale.setDefault(Locale.US);
	  Scanner sc = new Scanner(System.in);
	  
	  System.out.print("how many rooms will be rented ?");
	  int n = sc.nextInt();
	  
	  String[] Names = new String[10];
	  String[] Emails = new String[10];
	 
	  for (int  i=0; i<n; i++) {
		  System.out.println("data from "+ i +"person ");
		  int Room;
		  while (true) {
			  System.out.print("Room number (0-10): ");
		      Room = sc.nextInt();
		      
		      if (Room <0 || Room >=10 ) {
		    	  System.out.println("Invalid room number! Choose between 0 and 9");
		      }
		    	  else if (Names[Room] != null) {
		    		  System.out.println("Room already occupied! Choose another.");
		    	  }
		    	  else {
		    		  break;
		    	  }  	  
		      }
		    
		  System.out.print("name:");
		  Names[Room] = sc.next(); 
		  System.out.print("Email:");
		  Emails[Room] = sc.next(); 
	
	  }
	  System.out.println("Busy rooms:");
	  
	  for( int i = 0; i<10; i++) {
		  if (Names[i] != null) {
	    System.out.println("Room" + i + ":"
	    		+ Names[i] + ","
	    		+ Emails[i]);    
	}
	  
	   sc.close();
	  }
	  
	}
}
	  
	  

	


