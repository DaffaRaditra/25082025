public class Accounttest {
   public static void main(String[] args) {

        Bond bond1 = new Bond();
        bond1.setInterestRate(36); 
    }

    public static class Bond {
        public String name;
        public double balance;
        public double rate; 
        public int term;
        public int monthsRemaining;

        public void setInterestRate(int t) {
            term = t;

            if (term >= 0 && term <= 12) {
                rate = 0.05;
            } else if (term >= 13 && term <= 24) {
                rate = 0.06;
            } else if (term >= 25 && term <= 36) {
                rate = 0.07;
            } else if (term >= 37 && term <= 48) {
                rate = 0.08;
            } else if (term >= 49 && term <= 60) {
                rate = 0.09;
            } else {
                System.out.println("Invalid Term!");
                rate = 0;
            }
            monthsRemaining = term;
        }
    }
}
