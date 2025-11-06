public class  DebitCardPayment extends CardPayment {
    double availableBalance;
    private double percent;
    private double discountAmount;

    DebitCardPayment(double amount,String currency,String status,String referenceId, String cardNumber,String cardHolderName,String expiryDate,double availableBalance,double discountAmount){
        super(amount,currency,status,cardNumber,cardHolderName,expiryDate,referenceId);
        this.availableBalance=availableBalance;
        this.discountAmount=discountAmount;
    }

    @Override
    public void processPayment(){
        System.out.println("Debiting from account balance "+ availableBalance+"  for amount  "+amount);
    }

    void checkSufficientBalance(){
        System.out.println("Checking if balance covers amount");
    }


    public double applyDiscount(double percent) {
        this.percent = percent;
        double discountAmount = amount * (percent / 100.0);
        return amount - discountAmount;
    }

    @Override
    public double finalAmount() {
        return amount - discountAmount;
    }

}
