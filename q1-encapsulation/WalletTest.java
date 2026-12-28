
/*
Name: Obey Kian Billma
StudentID: 22465364
Question 1 Testing
*/

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet wallet1 = new MoMoWallet("Kofi" , "0245789321", "2345" );
        MoMoWallet wallet2 = new MoMoWallet("Akua", "0541236543", "8934");
    
    System.out.println( wallet1.deposit(500));
    System.out.println( wallet1.deposit(-500));
    
    System.out.println(wallet1.withdraw(100, "1224"));
    System.out.println(wallet1.withdraw(100, "2345"));
    System.out.println(wallet1.transfer(wallet2,200, "2345"));

    System.out.println(wallet1.withdraw(400, "2345"));



    MoMoWallet wallet3 = new MoMoWallet("Ama", "0266782345", "6290");
    System.out.println( wallet3.deposit(7000));
    
    System.out.println(wallet3.withdraw(5500, "6290"));
        System.out.println(wallet1.changePin("2345" , "6743"));


            System.out.println(wallet1);
                System.out.println(wallet2);



    


    }

}



