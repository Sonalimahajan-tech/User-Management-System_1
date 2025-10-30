package Entity;

import java.util.Scanner;

public class UserServiceIMPL implements UserService {
	User[] u = new User[5];

	@Override
	public void addUser() {

		Scanner sc = new Scanner(System.in);
		System.out.println("How many users you want to add");
		// ex: I want to add 3 users.
		int n = sc.nextInt();
		for (int i = 0; i < n; i++) {

			User user = new User();

			System.out.println("Add User Id");
			user.setUid(sc.nextInt());

			System.out.println("Add User Name");
			user.setName(sc.next());

			System.out.println("Add User EmailId");
			user.setEmailid(sc.next());

			System.out.println("Add User Mobile No");
			user.setMobileNo(sc.nextLong());

			System.out.println("Add User Address");
			user.setAddress(sc.next());

			u[i] = user;

		}

	}

	@Override
	public void getAllUsers() {
		for (User user : u) {
			if (user != null) {
				System.out.println(user);

			}
		}
	}

	private int getValidId() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the UserId");
		int uid = sc.nextInt();
		boolean flag = false;
		for (User user : u) {
			if (user != null && uid == user.getUid()) {
				flag = true;
			}
		}
		if (!flag) {
			System.out.println("Invalid Id");
			return getValidId();
		}
		return uid;
	}

	private int getValidIndexNumber(int uid) {
		int count = 0;

		for (User user : u) {
			if (user != null && uid == user.getUid()) {
				break;
			} else {
				count++;
			}
		}
		return count;

	}

	@Override
	public void getSingleUser() {
		int uid = getValidId();
		for (User user : u) {
			if (user != null && uid == user.getUid()) {
				System.out.println(user);
			}
		}

	}

	public void deleteUser() {
		int uid = getValidId();
		int validIndexNumber = getValidIndexNumber(uid);
		u[validIndexNumber] = null;
		System.out.println("User Deleted Successfully");
	}

	@Override
	public void updateUser() {

		boolean flag = true;
		while (flag) {

			System.out.println("Menu");
			System.out.println("1.Enter the uid");
			System.out.println("2.Enter the user name");
			System.out.println("3.Enter the user emailId");
			System.out.println("4.Enter the user MobileNo");
			System.out.println("5.Enter the address");
			System.out.println("6.Exist");

			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the Choice from above menu");
			int n = sc.nextInt();
			switch (n) {

			case 1:
				int uid = getValidId();
				System.out.println("Enter the new userId");
				int newUserId = sc.nextInt();
				for (User user : u) {
					if (user != null && uid == user.getUid()) {
						user.setUid(newUserId);
						System.out.println("User Id Update Successfully");

					}

				}
				break;

			case 2:
				int uid1 = getValidId();
				System.out.println("Enter new user name");
				String username = sc.next();
				for (User user : u) {
					if (user != null && uid1 == user.getUid()) {
						user.setName(username);
						System.out.println("User name updated successfully");

					}

				}
				break;

			case 3:
				int uid2 = getValidId();
				System.out.println("Enter the new emailid");
				String emailid = sc.next();
				for (User user : u) {
					if (user != null && uid2 == user.getUid()) {
						user.setEmailid(emailid);
						System.out.println("Email id Updated successfully");
					}

				}

				break;

			case 4:
				int uid3 = getValidId();
				System.out.println("Enter new mobile No");
				long mbno = sc.nextLong();
				for (User user : u) {
					if (user != null && uid3 == user.getUid()) {
						user.setMobileNo(mbno);
						System.out.println("Mobile No Updated successfully");

					}

				}
				break;

			case 5:
				int uid4 = getValidId();
				System.out.println("Enter new address");
				String address = sc.next();
				for (User user : u) {
					if (user != null && uid4 == user.getUid()) {
						user.setAddress(address);
						System.out.println("Mobile No Updated successfully");
					}
				}
				break;

			case 6:
				flag = false;
				break;

			case 7:
			default:
				System.out.println("Invalid Choice Enter Again");
			}

		}

	}

	@Override
	public void Exist() {
		// TODO Auto-generated method stub

	}

}
