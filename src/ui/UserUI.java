package ui;

import java.util.Scanner;

import model.LoginBean;
import model.UserBean;
import repository.UserRepository;

public class UserUI {

	UserRepository userRepo = new UserRepository();
	Scanner scan = new Scanner(System.in);
	PassportUI passUI = new PassportUI();
	
	public void chooseOption() {
		System.out.println("1. Register\n2. Login");
		System.out.print("Enter Option : ");
		int option= scan.nextInt();
		scan.nextLine();
		switch(option) {
			
			case 1: inputUserInfo(); break;
			case 2: loginUser(); break;
		}
	}
	
	public void inputUserInfo() {		
		System.out.println("***Register Form***");
		System.out.print("Enter Name : ");
		String name = scan.nextLine();
		System.out.print("Enter Email : ");
		String email = scan.nextLine();
		System.out.print("Enter Password : ");
		String password = scan.nextLine();
		
		UserBean obj = new UserBean();
		obj.setName(name);
		obj.setEmail(email);
		obj.setPassword(password);
		
		
		int i= userRepo.insertUser(obj);
		//System.out.println("i : "+i);
		
		if(i>0) {
			loginUser();
		}
		
	}
	
	public void loginUser() {
		System.out.println("***Login Form***");
		System.out.print("Enter Email : ");
		String email = scan.nextLine();
		System.out.print("Enter Password : ");
		String password = scan.nextLine();
		
		LoginBean obj = new LoginBean();
		obj.setEmail(email);
		obj.setPassword(password);
		
		UserBean user =userRepo.loginUser(obj);
		
		if(user==null) {
			System.err.println("Login Fail!");
			System.out.println();
			inputUserInfo();
		}else {
			System.out.println("Login Success!");
			passUI.chooseOption(user.getId());
			
		}
	}
}
