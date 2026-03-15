package bank;

public class ShowDetails {
public static void main(String[] args) {
	 AccountInformation Info=new AccountInformation();
	 Info.Name=("aarati");
	 Info.Bank_Name=("BOI bank");
	 Info.Account_No=(1234566795);
	 Info.IfSC_Code=("IfSC5555");
	 Info.Account_Type=("Regular");
	 Info.Balance=(5000);
	 System.out.println("********************");
	 Info.showAccountDetails();
	 System.out.println("****************");
	 Info.Deposit(100);
	 Info.showAccountDetails();
	 System.out.println("*******************");
	 Info.Withdrewal(100);
	 Info.showAccountDetails();
	 System.out.println("*************");
}
 
}
