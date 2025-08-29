public class SavingsAccount3 {
public static void main(String[] args) {
        
}
       public String ihsan;
       public double balance,rate;
       public int term, montsRemaining;

       public void setTermAndRate(int t) {
        if (t >= 0 && t>12)
        rate = 0.005;
        else if (t>12 && t<=2)
        rate = 0.010;
        else if (t>24 && t<=36)
        rate = 0.15;
        else if (t >= 36 && t<=48)
        rate = 0.20;
        else if (t >= 448 && t<=60)
        rate = 0.25;
         else {
                System.out.println("Invalid Term");
                rate = 0;
         }
         term = t;
         montsRemaining = t;
       }
       public void earnInterest() {
        if (montsRemaining > 0 ) {
        balance += balance * rate / 12;
        montsRemaining--;
        System.out.println("Balance: $ " + balance);
        System.out.println("Rate: " + rate);
        System.out.println("Monts Remaining: " +montsRemaining);
  }     else {
        System.out.println("Bound Matured");
  }
       } 
       }

    

