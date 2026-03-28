package jsp.edu.controller;

import java.sql.SQLException;
import java.util.Scanner;

import jsp.edu.dao.AdoptionDao;
import jsp.edu.dao.DogDao;
import jsp.edu.dao.UserDao;
import jsp.edu.entity.User;

public class Controller {
	
	 static Scanner sc=new Scanner(System.in);
	 static UserDao udao=new UserDao();
	 static  DogDao  ddao=new DogDao();
	 static	AdoptionDao adao=new AdoptionDao();
	 
	 
	 public static void main(String[] args) throws SQLException {
		 
		while(true) 
		{
		System.out.println("1.Register");
		System.out.println("2.Login");
		System.out.println("3.Exit");
		System.err.println("enter your choice:");
		int choice=sc.nextInt();

		
		switch(choice)
		{
		case 1:
			User u=new User();
			
			System.out.println("enter id:");
			u.setUser_id(sc.nextInt());
			System.out.println("enter name:");
			sc.nextLine();
			u.setName(sc.nextLine());
			System.out.println("enter email:");
			u.setEmail(sc.nextLine());
			System.out.println("enter password:");
			u.setPassword(sc.nextLine());
			
			int r=udao.register(u);
			if(r > 0) {
			    System.err.println("Register Successful");
			}
			break;
			
			
		case 2:
			 System.out.println("enter email:");
			 String email=sc.next();
			 System.out.println("enter password:");
			 String password=sc.next();
			 
			 int userId =udao.login(email,password);
			 
			 if(userId>0) 
			 {

                 System.err.println("Login Successful");
                 boolean flag = true;
                 
                 while(flag)
                 {
                	 System.out.println("1. View Available Dogs");
                	 System.out.println("2. Adopt Dog");
                	 System.out.println("3. View My Dogs");
                	 System.out.println("4. Return Dog");
                	 System.out.println("5. Logout");
                	 
                	 int ch=sc.nextInt();
                	
                	 switch(ch)
                	 {
                	 case 1:
                	 
                		  ddao.viewDogs();
                	  break;
                		  
                	 case 2:
                		    System.out.println("Enter Dog ID:");
                		    int dogId = sc.nextInt();

                		    if (ddao.isDogAvailable(dogId)) {
                		        if (adao.adoptDog(userId, dogId) > 0) {
                		            ddao.updateStatus(dogId, "Adopted");
                		            System.out.println("Adopted!");
                		        } else {
                		            System.out.println("Adoption Failed");
                		        }
                		    } else {
                		        System.out.println("Already Adopted");
                		    }
                		    break;

                		
                	  case 3:

                	  
                             adao.viewMyDogs(userId);
                             break;

                	  case 4:
                	  {
                	      System.out.println("Dog ID:");
                	      int Id1 = sc.nextInt();   

                	      if (adao.returnDog(userId, Id1) > 0) {
                	          ddao.updateStatus(Id1, "Available");
                	          System.out.println("Returned!");
                	      } else {
                	          System.out.println("You didn't adopt this dog");
                	      }
                	  }
                	      break;
                	 
                	  case 5:
                		  flag=true;
                	  default:
                          System.err.println("Logout Successful 🐕‍");
                  }
              }

             }else {
              System.out.println("Invalid Login");
          }
          break;

      case 3:
          System.err.println("Thank you!");
          return;

        }   
          }
      }
  }