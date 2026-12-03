// Main method
class Main {
    public static void main(String[] args) {

        BankAccount account = new BankAccount( "1123456", "Group 2", 500.0);

        
        account.printDetails();
        account.deposit(200);
        account.printDetails();
    }

}