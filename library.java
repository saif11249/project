package project_phase1;
import java.util.Scanner;
public class library {

	
	public static void main (String[] args) {
		
		Scanner input = new Scanner(System.in);
		  int nid1 = 11;
		  int nid2 = 12;
		  int nid3 = 13;
		  String name1 = "fahad";
		  String name2 = "saif";
		  String name3 = "yazzed";
		  int borrowed1 = 0;
		  int borrowed2 = 0;
		  int borrowed3 = 0;
		  int return1 = 0;
		  int return2 = 0;
		  int return3 = 0;
		  System.out.println("welcome to library");
		  String Choice1 = " ";
		  char choice1 = ' ';
		  do {
			  System.out.println("choose one");
			  System.out.println("1- log in as visitor");
			  System.out.println("2- log in as admin");
			  System.out.println("3 get out");
			  Choice1 = input.next();
			  choice1 = Choice1.charAt(0);
			  System.out.println(" ");
			  switch(choice1) {
			  
			  case '1' :
				  System.out.println("You have 3 accounts, please choose one");
				  System.out.println("1- " + name1 + "-" + nid1);
				  System.out.println("2-" + name2 + "-" + nid2);
				  System.out.println("3-" + name3 + "-" + nid3);
				  System.out.print(" enter the name please :");
				  String choice2 = input.next().toLowerCase();
				  
				  if (choice2.equals(name1) || choice2.equals(name2) || choice2.equals(name2));
				  float fees = 0.5f;
				  int borrowbook;
				  String Choice3;
				  char choice3;
				  do {
					  System.out.println("choose one service:");
						 System.out.println("1-show how many book you borrowed " + choice2);
						 System.out.println(" 2- borrowed book");
						 System.out.println("3- returen book ");
						 System.out.println("4- summry");
						 System.out.println("5-get out to main menu ");
						 Choice3 = input.next();
						 choice3 = Choice3.charAt(0);
						 
						 switch (choice3) {
						 case '1' :
							 System.out.println("you have borrowed" + borrowed1 );
							 break;
						 case '2' :
							 
							 
							 if (borrowed1 <= 5 && borrowed1 >=1) {
								 String Choice4;
								 char choice4;
								 System.out.println("how many book you want borrow");
								 Choice4 = input.next();
								 choice4 = Choice4.charAt(0);
								 
								 switch (choice4) {
								 case '1' :
							 System.out.println("you have borrowed one book");
							 fees = (1 * 0.5f);
							 borrowed1++;
							  break;
								 case '2' :
								System.out.println("you have borrowed two books");
							 fees = (2 * 0.5f);
							 borrowed1+=2;
							 break;
								 case '3' :
									 System.out.println("you have borrowed three books");
									 fees = (3*0.5f);
									 borrowed1 +=3;
									 break;
								 case '4' :
									 System.out.println("you have borrowed four books");
									 fees= ( 4 * 0.5f);
									 borrowed1 +=4;
											 break;
								 case '5' :
									 System.out.println("you have borrowed five books");
									 fees= ( 5 * 0.5f);
									 borrowed1 +=5;
											 break;
											 default :
												 System.out.println("choose a number between 1 and 5");
								 }
												 else 
													 System.out.println("choose a number between the range 1-5");			 
							 }
							 default:
								 System.out.println("invalid operation, try again");
						 case '3' :
							 if (return1 >=1 && return1<=5) {
								  String Choice5;
								  char choice5;
								  System.out.print("enter how many book you want return");
								  Choice5 = input.next();
								  choice5 = Choice5.charAt(0);
								 switch (choice5) {
								case '1' :
									 System.out.println("you return one book");
									 return1++;
									 borrowed1--;
									 break;
								case '2' :
									 System.out.println("you return two book");
									 return1+=2;
									 borrowed1-=2;
									 break;
								case '3' :
									 System.out.println("you return three book");
									 return1+=3;
									 borrowed1-=3;
									 break;
								case '4' :
									 System.out.println("you return two book");
									 return1+=4;
									 borrowed1-=4;
									 break;
								case '5' :
									 System.out.println("you return two book");
									 return1+=5;
									 borrowed1-=5;
									 break;
									 default :
										 System.out.println("enter a number between the range 1-5");
								 }	 
								 
								 else 
									 System.out.println("invaild operation , try again"); }
							 default :
								 System.out.println("invalid operation, try again");
						 
							 
							 
							 
							 
							 
						 } 
						 }
							 
					  
				  } while(!Choice3.equals("5"));
				  
				  
			  
				  
				  
				  
				  
				  
				  
				  
				  



				  
			  
			  
				
			    
		  
			  case '2' :
				  
				  break;
				    	
				    	
			  case'3' :  
				    	
				  break;
				  default : 
					  System.out.println("invailid operation. try again");
					  break; 
			  }
		   while(!Choice1.equals('3'));
		  System.out.println("good bye, log out");
	}

}
