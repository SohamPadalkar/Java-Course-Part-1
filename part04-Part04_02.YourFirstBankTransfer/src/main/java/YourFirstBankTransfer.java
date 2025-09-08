
public class YourFirstBankTransfer {

    public static void main(String[] args) {
        // Do not touch the code in Account.java
        // write your program here
        Account myAccount = new Account("Matthews account", 1000);
        Account newAccount = new Account("My account", 0);
        
        myAccount.withdrawal(100);
        
        newAccount.deposit(100);
        
        System.out.println(myAccount);
        System.out.println(newAccount);
    }
}
