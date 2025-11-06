public class CreditCardPayment extends CardPayment implements Discount {
    double creditLimit;
    private double discountAmount;

    CreditCardPayment(double amount,String currency,String status,
                      String referenceId, String cardNumber,
                      String cardHolderName,String expiryDate,double creditLimit, double discountAmount){
        super(amount, currency, status, referenceId, cardNumber, cardHolderName, expiryDate);
        this.creditLimit = creditLimit;
        this.discountAmount=discountAmount;
    }


    @Override
    public void processPayment(){
        System.out.println("Charging credit card with limit"+ creditLimit+  "for amount" +amount);
    }

    void applyInterest(){
        System.out.println("Applying interest if payment is not settled by due date");
    }

    @Override
    public double applyDiscount(double percent) {
        discountAmount = amount * (percent / 100.0);
        return amount - discountAmount;
    }

    @Override
    public double finalAmount() {
        return amount - discountAmount;
    }
}
