package ui;

import java.time.LocalDate;
import java.util.Scanner;

import model.PassportBean;
import repository.PassportRepository;

public class PassportUI {

	Scanner scan = new Scanner(System.in);
	PassportRepository passRepo = new PassportRepository();

	public void chooseOption(int userId) {
		System.out.println("1. Create Passport\n2. Show Passport\n3. Update Passport\n4. Delete Passport");
		System.out.print("Enter Option: ");
		int option = scan.nextInt();
		switch (option) {
		case 1:
			createPassport(userId);
			break;
		case 2:
			getPassport(userId);
			break;
		case 3:
			break;
		case 4:
			break;

		}
	}

	public void createPassport(int userId) {

		System.out.println("***Create Passport Form***");
		System.out.print("Enter Passport Type : ");
		String type = scan.next();
		System.out.print("Enter Passport Number : ");
		String number = scan.next();
		System.out.println("Enter Nationality : ");
		String nationality = scan.next();

		PassportBean obj = new PassportBean();

		obj.setPassportType(type);
		obj.setPassportNumber(number);
		obj.setNationality(nationality);

		obj.setIssueDate(LocalDate.now());

		int year = obj.getIssueDate().getYear() + 5;
		int month = obj.getIssueDate().getMonth().getValue();
		int day = obj.getIssueDate().getDayOfMonth();

		obj.setExpiryDate(LocalDate.of(year, month, day));

		//System.out.println("issue : " + obj.getIssueDate());
		//System.out.println("expiry : " + obj.getExpiryDate());
		
		int i=passRepo.insertPassport(userId,obj);
		if(i>0) {
			System.out.println("Passport Create Successful!");
			
		}

	}

	public void getPassport(int userId) {

	}
}
