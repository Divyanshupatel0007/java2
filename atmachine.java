  import java.util.*;
  class Atm{
    float balance=10000;
    int pin=9336 ;
    int i=0;
    public void checkpin(){
       // while(pin!=enterpin){
        System.out.print("enter your Pin=");
        Scanner x = new Scanner (System.in);
        int enterpin = x.nextInt();
        
        if(enterpin==pin){
            menu();
        }
        else{
            System.out.println("invald password");
        }
        i++;
   // }
    }
    public void menu(){
        System.out.println();
        System.out.println("enter your choice");
        System.out.println("1->check A/C Balance");
        System.out.println("2->Withdraw your money");
        System.out.println("3->Deposit Money");
        System.out.println("4->exit");
        System.out.println();
        System.out.print("enter your choice 1/2/3/4 =");
        Scanner sc = new Scanner(System.in);
        int menus = sc.nextInt();
        if(menus ==1){
            checkbalance();
        }
        else if (menus==2){
            Withdraw();
        }
   else if(menus == 3){
    deposit();
  }
      else if (menus ==4){
     thanks();
  }
   else{
    System.out.println("enter a valid choice");
 menu();
   }
 System.out.println();
    }
 public void checkbalance(){
    System.out.println("=>balance->"+ balance);
    menu();
 }
 public void Withdraw(){
    System.out.print("enter amount to withdraw=");
    Scanner sc = new Scanner(System.in);
    float money = sc.nextInt();
    if(money>balance){
        System.out.println("=>insufficient balance");
        System.out.println();
        menu();
    }
    else{
        balance = balance - money;
        System.out.println("=>money withdrawal sucessfull");
        menu();
         System.out.println();
    }
    
 }
 public void deposit(){
    System.out.print("enter your deposit money=");
    Scanner sc = new Scanner(System.in);
    float depomoney = sc.nextInt();
    balance = balance + depomoney ;
    System.out.println("=>money deposited sucessfully");
    menu();
     System.out.println();
 }
 public void thanks(){
    System.out.println("THANK YOU");
 }
}

public class atmachine {
    public static void main(String args []){
        Atm obj = new Atm();
        obj.checkpin();
    }
    
}
