import java.util.Scanner; 
class bank {
	 int bal=0;
	 Scanner sc= new Scanner(System.in);
	 public void deposit() {
		 System.out.println("Enter the amount to deposit");
		 int dep = sc.nextInt();
		 bal=dep+bal;
		 System.out.println("Amount deposited");
		 System.out.println("Balance:"+bal);
	 }
	 public void withdraw() {
		 if(bal==0) {
		 System.out.println("Insufficient balance");
		 }
		 else {
			 System.out.println("Enter the amount to withdraw");
			 int draw = sc.nextInt();
			 if(draw>bal) {
				 System.out.println("Insufficient balance");
			 }
			 else {
				 bal=bal-draw;
				 System.out.println("Balance:"+bal);
			 }
		 }
		 
		 
	 }
	 public void balance() {
		 System.out.println("Balance:"+bal);
	 }
}

class bankdemo{
	public static void main(String[] args) {
		 
		bank b=new bank();
		         while(true) {

		 Scanner in= new Scanner(System.in);
		 System.out.println("Welcome to the bank\n\nChoose an option");
		 System.out.println("1.Balance\n2.Deposit\n3.Withdraw\n4.Exit");
		 int choice=in.nextInt();
		 
		 switch(choice) {
		 case 1:b.balance();
			        break;
		 case 2:b.deposit();
			        break; 
		 case 3:b.withdraw();
				    break;
		 case 4:System.exit(0);break;
		 default:
		        System.out.println("Invalid choice");
		  in.close();
		 }
 
	}
}
}



























