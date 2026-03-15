package bank;

public class AccountInformation {
String Name;
String Bank_Name;
long Account_No;
String  Account_Type;
long Balance;
String IfSC_Code;

void showAccountDetails() {
	System.out.println(" Name->"+Name);
	System.out.println(" BankName->"+Bank_Name);
	System.out.println(" Account_No->"+Account_No);
	System.out.println("  Account_Type->"+ Account_Type);
	System.out.println(" Balance->"+Balance);
	}
void Deposit(int amount) {
	Balance=Balance+amount;
}
void Withdrewal(int amount) {
	Balance=Balance-amount;
}
}



