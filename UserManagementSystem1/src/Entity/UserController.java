package Entity;

import java.util.Scanner;

public class UserController {

	public static void main(String[] args) {

		UserService us = new UserServiceIMPL();

		boolean flag = true;
		while (flag) {

			System.out.println("Welcome to the user Management System");
			System.out.println("Menu");
			System.out.println("1.addUser");
			System.out.println("2.getAllUser");
			System.out.println("3.getSingleUser");
			System.out.println("4.updateUser");
			System.out.println("5.Exist");
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter choice from above menu");
			int ch = sc.nextInt();

			switch (ch) {

			case 1:
				us.addUser();
				break;

			case 2:
				us.getAllUsers();
				break;

			case 3:
				us.getSingleUser();
				break;

			case 4:
				us.updateUser();
				break;

			case 5:
				us.Exist();
				break;

			case 6:
				flag = false;
				break;

			case 7:
			default:
				System.out.println("Invalid Choice");
				break;

			}
		}
		System.out.println("User Application Completed");
	}

}
