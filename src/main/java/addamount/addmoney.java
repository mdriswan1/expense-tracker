package addamount;

public class addmoney {
	private int id;
	private String purpose;
	private double amount;
	private double balance;
	private String in_ot;
	public String getIn_ot() {
		return in_ot;
	}
	public void setIn_ot(String in_ot) {
		this.in_ot = in_ot;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getPurpose() {
		return purpose;
	}
	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	@Override
	public String toString() {
		return "addmoney [id=" + id + ", purpose=" + purpose + ", amount=" + amount + ", balance=" + balance + "]";
	}
	
}
