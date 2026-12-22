package abstaction;

public class BankMain {
    public static void main(String[] args) {
        SBI sbi = new SBI();
        HDFC hdfc = new HDFC();
        PNB pnb = new PNB();

        System.out.println("Rate Of Intrest SBI:"+ sbi.GetRateOfIntrest());
        System.out.println("Rate Of Intrest HDFC:"+ hdfc.GetRateOfIntrest());
        System.out.println("Rate Of Intrest PNB:"+ pnb.GetRateOfIntrest());
    }
}
