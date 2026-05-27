
package lalala;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author brian
 */
public class Lalala {



// Stored balances of all accounts: Virtual, Savings And debit Accounts with the amount of money indicated.
    
   
    static double balance = 10000;
    static double sBalance = 5000;
    static double vBalance = 1500;
    
    
    
    
static void checkBalance(){
    // A method used to check the balance of the main (Debit) account.
        System.out.println("Your available balance is R " +balance);
        System.out.println("Thank you for continuing to trust us with your banking journey. We truly value your support and loyalty. ");
               System.out.println("Remember, the right bank is not just about money — it’s about having a partner that grows with you, supports your ");  
                System.out.println("goals, and makes life easier every day. We are committed to giving you the best service and helping you build a stronger future.");
                System.out.println("Stay with us, the best is still ahead.");
        
}

static void withdrawal(){
  // A method used to store the process of withdrawing money from the main account 
    double wAmount;
     int choice;
   //Scanner : imported in order to capture user input. 
    Scanner d = new Scanner (System.in);
    System.out.println("Enter the amount that you wish to withdraw");
    wAmount = d.nextDouble();
    
    // An 'if statement' used to ensure that money is not withdrawn from the account if the withdrawal amount is greater than the present balance or if there is no money in the account.
do{ // A "do while" is implemented to ensure that a loop/recurrence of a previous issue is dealt with gracefully.
    if(wAmount < balance && wAmount > 0){
    // if the conditions are met, the withdrawal amount is subtracted from the current available balance and the remainder is displayed for the user to see how much money is left in their account. .
         balance = balance - wAmount;
     
     System.out.println("Your new balance is R"+balance);
System.out.println("Thank you for continuing to trust us with your banking journey. We truly value your support and loyalty. ");
               System.out.println("Remember, the right bank is not just about money — it’s about having a partner that grows with you, supports your ");  
                System.out.println("goals, and makes life easier every day. We are committed to giving you the best service and helping you build a stronger future.");
                System.out.println("Stay with us, the best is still ahead.");
                System.out.println(" ");
                System.out.println("Enter 1 if you'd like to withdraw more money");
                System.out.println("Enter 2 if you'd like to go back to the main menu");
                choice = d.nextInt();
                switch(choice){
    case 1 : withdrawal();
    break;

    case 2 :menu();
    break;

default : System.out.println(" ");
System.out.println(" Enter 1 if you'd like to withdraw more money");
                System.out.println("Enter 2 if you'd like to go back to the main menu");
}
}
// If the condition is not met, the user is given the platform to retry this process.
else if(balance < wAmount) {
    System.out.println("Withdrawal amount is larger than the available balance");
    System.out.println("Enter a valid amount");
    withdrawal();
    
}

else{   
    System.out.println(" Enter 1 if you'd still like to withdraw money");
                System.out.println("Enter 2 if you'd like to go back to the main menu");
                    choice = d.nextInt();
                    switch(choice){
    case 1 : withdrawal();
    break;

    case 2 : menu();
    break;
    //A 'default' feature is included to ensure that the user inputs values of a specific index.
default : System.out.println(" ");
System.out.println(" Enter 1 if you'd like to withdraw more money");
                System.out.println("Enter 2 if you'd like to go back to the main menu");
}
}
    //This will repeated until the conditions are met and the procedure is successful.
}while(wAmount > balance || wAmount == 0);
 
}

static void deposit(){
// A method used to store the process of depositing money from the main account 
    int option;
    double dAmount;
    //Scanner : imported in order to capture user input.
Scanner e = new Scanner (System.in);
    System.out.println("Enter the amount you wish to deposit");
    dAmount = e.nextDouble();
   // An if statement that has been implemented to ensure the user inputs a value/money more than 0.
do{ // A "do while" is implemented to ensure that a loop/recurrence of a previous issue is dealt with gracefully.
        if(dAmount > 0){
        
         balance = balance + dAmount;
     
     System.out.println("Your new balance is "+balance);
     System.out.println("Enter 1 if you'd like to deposit more money");
     System.out.println("Enter 2 if you'd like to go back to the main menu");
     option = e.nextInt();
     
     switch(option){
         case 1 : deposit();
         break;
         
         case 2 : menu();
         break;
         
         default : System.out.println("Enter a valid value");
     }
     
        System.out.println("Thank you for continuing to trust us with your banking journey. We truly value your support and loyalty. ");
               System.out.println("Remember, the right bank is not just about money — it’s about having a partner that grows with you, supports your ");  
                System.out.println("goals, and makes life easier every day. We are committed to giving you the best service and helping you build a stronger future.");
                System.out.println("Stay with us, the best is still ahead.");
}
        else if(dAmount == 0){
    System.out.println("invalid amount entered");
    deposit();
    
    
    
}
        else{
            System.out.println("tjo");
        }
}while(dAmount == 0);
// this process and its condition will continue to loop until the user enters a value
    

}

static void transfer(){
   // A method used to store the process of depositing money from the main account
    int choose;
    int accNumber;
    String accHolder;
    String bank;
    double tAmount;
    //Scanner : imported in order to capture user input.
    
    Scanner tr =new Scanner (System.in);
    
    System.out.println("Enter the Account Holder's name :");
     accHolder = tr.nextLine();
    
    System.out.println("Enter the bank of the Account Holder :");
    bank = tr.nextLine();
    
    System.out.println("Enter the account number of the person whom you wish to transfer money to :");
    accNumber = tr.nextInt();
    
    System.out.println("Enter the amount you wish to transfer");
    tAmount = tr.nextDouble();
    

    
    // An if statement that has been implemented to ensure the user inputs a value/money more than 0.
    if(tAmount > 0 && tAmount < balance){
        balance = balance - tAmount;
        
        System.out.println("Account Holder : "+accHolder);
        System.out.println("Account Number : "+accNumber);
        System.out.println("Bank : "+bank);
        System.out.println("Transfer Amount "+tAmount);
        System.out.println(" ");
        System.out.println("Funds have been successfully transferred");
        System.out.println("Remaining balance is "+balance);
        System.out.println("////////////////////////////////////////////////////");
    }
    else{
        System.out.println("Transfer failed ");
        System.out.println("Try Again");
        System.out.println("////////////////////////////////////////////////////");
    }
    System.out.println(" ");
    System.out.println("If you wish to transfer more money, enter 1");
    System.out.println("If you wish to go back to the main menu press 2");
    choose = tr.nextInt();
    System.out.println("    ");
    switch(choose){
        case 1 : transfer();
        break;
        
        case 2 : menu();
        break;
        
        default : System.out.println("Enter a number either 1 or 2");
    }
    
}

static void diffAccount(){
    
    int choice;
    // A Method has been used to store the process of 
    
    String[] accounts = {"adMin","M.Mhlabi","N.Nxumalo","G.Ndaya","L.June","V.Diesel"};
    int[] accountID = {0000,1003,1002,1001,1004,1005};
    String[] accType = {"Savings", "Credit", "Debit","Credit","Savings","Debit"};
    String[] activity = {"Active","Disabled","In-active","Active","Disabled","In-active"};
    System.out.println("Enter the number (0-5) of the account details you wish to preview");
    Scanner ac = new Scanner (System.in);
    choice = ac.nextInt();
    if(choice >= 0 && choice < accounts.length){
        
        System.out.println("Account Holder : " +accounts[choice]);
    System.out.println("Account ID : " +accountID[choice]);
    System.out.println("Account type : "+accType[choice]);
    System.out.println("Active : "+activity[choice]);
    
    System.out.println("Thank you for continuing to trust us with your banking journey. We truly value your support and loyalty. ");
               System.out.println("Remember, the right bank is not just about money — it’s about having a partner that grows with you, supports your ");  
                System.out.println("goals, and makes life easier every day. We are committed to giving you the best service and helping you build a stronger future.");
                System.out.println("Stay with us, the best is still ahead.");
                
    }
    else{
            System.out.println("Invalid Input");
            
    }
    }
    
    


   static void delete(){
       
       String option;
       
       Scanner sc = new Scanner (System.in);
       System.out.println("You have selected delete account");
       System.out.println("All of your funds will be allocated to THE D.I.A.L TRUST BANK branch of your choice where ");
       System.out.println("you can discuss how you would like your funds to be handled.");
       System.out.println("Do you wish to continue?");
       System.out.println("yes or no");
       option = sc.nextLine();
       
       if(option.contains("yes")){
           balance = balance - balance;
           System.out.println("Your available balance is "+balance);
           menu();
       }
       else if(option.equals("no")){
           
           menu();
       }
       
       else{
           System.out.println(" Enter either 'yes' or 'no'");
       }
       
       
}
   
static void accountManagement(){
    
    int option;
    String[] debit = {"Greg Black", "01234567", "Debit Account",};
    String[] credit = {"Greg Black","09876543","Credit Account"};
    String answer;
    Scanner am = new Scanner (System.in);
    
    System.out.println("Enter the account you wish to access");
    System.out.println("Enter 'debit' to access your debit account");
    System.out.println("Enter 'credit' to access your credit account");
    answer = am.nextLine();
    
    if(answer.equals("debit")){
        System.out.println("You have chosen to access your Virtual Account");
        System.out.println("");
        System.out.println("Account holder : "+debit[0]);
        System.out.println("Account Number : "+debit[1]);
        System.out.println("Account type : "+debit[2]);
        System.out.println("");
    }
    else if(answer.equals("credit")){
        System.out.println("You have chosen to access your savings account");
        System.out.println("You have chosen to access your Virtual Account");
        System.out.println("");
        System.out.println("Account holder : "+credit[0]);
        System.out.println("Account Number : "+credit[1]);
        System.out.println("Account type : "+credit[2]);
        System.out.println("");
    }
    else{
        System.out.println("Invalid entry!");
        System.out.println("Enter 'credit' or 'debit' ");
    }
    
    System.out.println("Enter 1 go back");
    System.out.println("Enter 2 to acces the main menu");
    option = am.nextInt();
    
    switch(option){
        case 1 : accountManagement();
        break;
        
        case 2 : menu();
        break;
        
        default : System.out.println("Enter an option either 1 or 2");
    }

}

static void loan(){
    // A method used to store the process of client loans.
    Scanner l = new Scanner(System.in);
    
    // All relevant client information is stored with relevant data types.
    String name;
    int accNumber;
    int[] days = {30,60};
    int idNo;
    double amount;
    double dueAmount;
    double[] percentage = {12.4,18};
    // Arrays have been utilised to store multiple values based on the user input.
    
    System.out.println("Enter your fullname and surname");
    name = l.nextLine();
    
    System.out.println("Enter your ID number");
    idNo = l.nextInt();    
    
    System.out.println("Enter your account number");
    accNumber = l.nextInt();
    
    
    System.out.println("Enter the amount you wish to loan");
    amount = l.nextDouble();
    
    // Implementation of an if statement to ensure the client is indexed into the right category based on their input.
    if(amount <= 5000){
        
        dueAmount = amount * percentage[0];
        
        System.out.println("Client : " +name);
        System.out.println("Account Number : " +accNumber);
        System.out.println("Amount loaned : " +amount);
        System.out.println("Amount due : " +dueAmount);
        System.out.println("Amount of days to make payment : " +days[0]);
        System.out.println(" ");
        System.out.println("//////////////////////////////////////////////");
    }
    else if(amount > 5000 && amount <= 20000){
        
        dueAmount = amount * percentage[1];
        
        System.out.println("Client : " +name);
        System.out.println("Account Number : " +accNumber);
        System.out.println("Amount loaned : " +amount);
        System.out.println("Amount due : " +dueAmount);
        System.out.println("Amount of days to make payment : " +days[1]);
        System.out.println(" ");
        System.out.println("//////////////////////////////////////////////");

    }

    else if(amount > 20000){
        
        dueAmount = amount * percentage[1];
        
        System.out.println("Client : " +name);
        System.out.println("Account Number : " +accNumber);
        System.out.println("Amount loaned : " +amount);
        System.out.println("Amount due : " +dueAmount);
        System.out.println("Amount of days to make payment : " +days[1]);
    }    
    
    else{
        System.out.println("Invalid input");
        loan();
    }
    
}

static void registration(){
    
    // Registration of account with the use of arrays.
    
   String naam[] =  new String[1];
   String password[] = new String[1];
   String name;
   String pass;
   int opttion;
    
    Scanner g = new Scanner (System.in);
   
   System.out.println("Enter your name and surname");
   naam[0] = g.nextLine();
   
   System.out.println("Enter your password ");
   password[0] = g.nextLine();
   
    do{
    System.out.println("Your Credentials have successfully been captured into our database");
    System.out.println("Enter 1 to view your username and password");
    System.out.println("Enter 2 to login");
    System.out.println("Enter 3 to Go back to the login menu");
    
    opttion = g.nextInt();
    
switch(opttion){
        case 1 : System.out.println(Arrays.toString(naam));
                 System.out.println(Arrays.toString(password));
        break;
        
        case 2 : System.out.println("Enter your username");
        name = g.nextLine();
                 System.out.println("Enter your password");
        pass = g.nextLine();
        
        if(name.equals(naam[0]) &&  pass.equals(password[0])){
               System.out.println("LOGN SUCCESSFUL");
               }
               else{
                       System.out.println("INVALID CREDENTIALS");
                       }
        break;
        case 3 : login();
        break;
        default : System.out.println("Enter a number from 1 - 3");
        }
    } while (opttion != 3);
    
}

static void eLogin(){
        
    //Employee Login
    
    String uname;
    String pword;
    String employee = "Sarah Black";
    String ePword = "poes";
    String eIdentity = "052005";
    
    Scanner a = new Scanner (System.in);
    Scanner b = new Scanner (System.in);
    System.out.println("Enter Your Employee ID");
    uname = a.nextLine();
    System.out.println("Enter your Password");
    pword = b.nextLine();
    
    if(eIdentity.equals(uname) && ePword.equals(pword)){
        System.out.println("Login Successful");
        System.out.println("Welcome "+employee);
        eMenu();
    }
    else{
        System.out.println("INVALID LOGIN CREDENTIALS!!!");
        eLogin();
    }
            
            
}

static void eMenu(){
    
    int options;
    
      do{
         
     Scanner f = new Scanner  (System.in);
     // Each option is a procedure of transactions or account manipulation.

     System.out.println("Enter 1 to Access a different Account");
     System.out.println("Enter 2 to Manage accounts");
     System.out.println("Enter 3 to delete your account");
     System.out.println("Enter 4 to Exit the bank");
     options = f.nextInt();
     
     switch(options){
         case 1 : diffAccount();
         break;
         
         case 2 : accountManagement();
         break;
         
         case 3 : delete();
         break;
         
         case 4 : exit();
         break;
         
         default : System.out.println("Enter a number between 1-4 ");
     }
     
  } while(options < 4);
 }
    


 static void cLogin(){
    //Customer Login.
     
    String uname;
    String pword;
    String customer = "Graca Ndaya";
    String cIdentity = "042006";
    String cPin = "0404";
     
    Scanner a = new Scanner (System.in);
    Scanner c = new Scanner (System.in);
    System.out.println("Enter Your Account ID");
    uname = a.nextLine();
    System.out.println("Enter your PIN");
    pword = c.nextLine();
    
    if(cIdentity.equals(uname) && cPin.equals(pword)){
        
        menu();
    }
    else{
        System.out.println("INVALID LOGIN CREDENTIALS!!!");
        cLogin();
    }           
}

 static void exit(){
     // An exiting message.
     System.out.println("Have a good day");
         System.out.println("========================================================");
        System.out.println("Thank you for continuing to trust us with your banking journey. We truly value your support and loyalty. ");
               System.out.println("Remember, the right bank is not just about money — it’s about having a partner that grows with you, supports your ");  
                System.out.println("goals, and makes life easier every day. We are committed to giving you the best service and helping you build a stronger future.");
                System.out.println("Stay with us, the best is still ahead.");
 }
 
 static void menu(){
     
     int options;
     
  do{
         
     Scanner f = new Scanner  (System.in);
     // Each option is a procedure of transactions or account manipulation.
     System.out.println("Enter 1 to Check Your Balance");
     System.out.println("Enter 2 to Withdraw Money from your account");
     System.out.println("Enter 3 to Deposit money into your account");
     System.out.println("Enter 4 to transer money into a different account");
     System.out.println("Enter 5 to Access a different Account");
     System.out.println("Enter 6 to Manage your account");
     System.out.println("Enter 7 to delete your account");
     System.out.println("Enter 8 to Exit the bank");
     
     options = f.nextInt();
     
     switch(options){
         case 1 : checkBalance();
         break;
          case 2 : withdrawal();
         break;
          case 3 : deposit();
         break;
         case 4 : transfer();
          break;
          case 5 : diffAccount();
          break;
          case 6 : accountManagement();
         break;
           case 7 : delete();
         break;
          case 8 : exit();
          login();
         break;
         
          default :
              System.out.println("CHOOSE An NUMBER BETWEEN 1 - 8 WITH THE CORRESPONDING OPTIONS ON THE MENU");
     }
  } while(options < 8);
 }
 
 static void login(){
   
     //A Method stores the procedure of which action the user would like to take.

    int option;
     
    Scanner s = new Scanner(System.in);
    System.out.println("===WELCOME TO NigBank===");
    System.out.println("Enter 1 to Login As an Employee ");
    System.out.println("Enter 2 to Login As a Customer ");
    System.out.println("Enter 3 to Register ");
    
    option = s.nextInt();
    // Implementation of the switch case to ensure ease of login and registration.
    switch(option){
        case 1 : eLogin();
            break;
        case 2 : cLogin();
            break;
        case 3 :
            registration();
            break;
            
        default : System.out.println("ENTER 1 OR 2 OR 3");
        
        
    }
    
            
}
 
    public static void main(String[] args) {
    //The login method is called in the main, as it is linked to all the other methods.
        login();
    }
}
    

