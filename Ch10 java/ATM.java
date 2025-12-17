import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in);

        Account[] accounts = new Account[10];
        for (int i = 0; i < accounts.length; i++) {
            accounts[i] = new Account(i, 100.0);
        }
        while (true) {
            System.out.print("Enter an account id: ");
            int id = scan.nextInt();
        

        if (id <0 || id >= accounts.length) {
            System.out.println("invalid id. Try again!");
            
        }
    
    
    
        Account currAccount = accounts[id]; 
        int choice = 0;
    

        while (choice != 4) {
            System.out.println("\nMain menu");
            System.out.println("1: check balance");
            System.out.println("2: withdraw");
            System.out.println("3: deposit");
            System.out.println("4: exit");
            System.out.print("Enter a choice: ");
            choice = scan.nextInt();

        

        switch (choice) {
            case 1:
                System.out.printf("The balance is $%.2f%n", currAccount.getBalance());
                break;
            case 2:
                System.out.print("Enter an amount to withdraw: ");
                double withdrawAmount = scan.nextDouble();
                currAccount.withdraw(withdrawAmount);
                break;
            case 3:
                System.out.print("Enter an amount to deposit: ");
                double depositAmount = scan.nextDouble();
                currAccount.deposit(depositAmount);
                break;
            case 4:
                System.out.print("Exiting menu...");
                break;
            default:
                System.out.print("Invaild Choice!");
        }
    }
    }
    
       
}

}