package Entity;

public class User {

	private int uid;

	private String name;

	private String emailid;

	private long mobileNo;

	private String address;

	@Override
	public String toString() {
		return "User [uid=" + uid + ", name=" + name + ", emailid=" + emailid + ", mobileNo=" + mobileNo + ", address="
				+ address + "]";
	}

	public int getUid() {
		return uid;
	}

	public void setUid(int uid) {
		this.uid = uid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmailid() {
		return emailid;
	}

	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}

	public long getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(long mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

}
