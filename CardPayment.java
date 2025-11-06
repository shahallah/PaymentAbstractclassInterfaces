public abstract class  CardPayment extends Payment{
    String cardNumber;
    String cardHolderName;
    String expiryDate;

    CardPayment(double amount,String currency,String status,String referenceId, String cardNumber,String cardHolderName,String expiryDate){
        super(amount,currency,status,referenceId);
        this.cardNumber=cardNumber;
        this.cardHolderName=cardHolderName;
        this.expiryDate=expiryDate;
    }

    @Override
   public void processPayment(){
        System.out.println("Authorizing card payment for " +cardHolderName);
    }

    @Override
    public boolean validate() {
        return cardNumber != null && !cardNumber.isEmpty()
                && expiryDate != null && !expiryDate.isEmpty();
    }

    public abstract double finalAmount();
}
