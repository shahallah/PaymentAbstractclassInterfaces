import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        CashOnDelivery c1=new CashOnDelivery(2500.00,"LKR","COMPLETED","7A,Subodarama Road,Dehiwala","BNH4567");
        BankTransfer b1=new BankTransfer(3400.00,"USD","COMPLETED","AQR5644","Amana Bank","09871221088","QCN00765");
        CreditCardPayment credit1=new CreditCardPayment(20000.00,"LKR","COMPLETED","567867890072","Zayn","08/09/2030","13/07/2030",60000,10);
        DebitCardPayment debit1=new DebitCardPayment(4500.00,"USD","COMPLETED","448903225674","Melissa Phang","03/05/2028","24/11/2028",10000,25);

        // Test each object
        c1.processPayment();
        b1.processPayment();
        credit1.applyDiscount(10);
        credit1.processPayment();
        debit1.applyDiscount(5);
        debit1.processPayment();

        // Validate
        System.out.println(c1.validate());
        System.out.println(credit1.finalAmount());

        // Receipt
        c1.generateReceipt();


    }
}