package methods_parameters;
class bankAccount{
	private double balance;
	public double getbalance(){
		return balance;
		
		
	}
	public void deposite(double amount) {
		if (amount>0) {
			balance=balance+amount;
			System.out.print("Amound Deposited");
		}
		else {
			System.out.print("invalid");
		}
	}
    public void withdrawel(double amount) {
    	if(amount>0 && amount<=balance) {
			balance-=amount;
			System.out.println("withdraw successful");
		}
		else {
			System.out.println("no sufficient amount");
		}
    }
}

public class encapsulation {
	

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		bankAccount b=new bankAccount();
		b.deposite(1000);
		b.withdrawel(200);
		System.out.println(b.getbalance());


	}

}
