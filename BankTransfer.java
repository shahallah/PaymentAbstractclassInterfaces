public class BankTransfer extends Payment {
        String bankName;
        String accountNumber;
        String referenceCode;

    BankTransfer(double amount,String currency,String status,String referenceId,String bankName,String accountNumber,String referenceCode){
            super(amount,currency,status,referenceId);
            this.bankName=bankName;
            this.accountNumber  =accountNumber;
            this.referenceCode=referenceCode;
        }
    @Override
    public void processPayment() {
            System.out.println("Initiating bank transfer to "+bankName+"using account" +accountNumber+" with reference" + referenceCode );
        }

    public boolean validate() {
        return bankName != null && !bankName.isEmpty();
    }
}
