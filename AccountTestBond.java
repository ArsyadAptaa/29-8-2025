public class AccountTestBond {
public static void main(String[] args) {
    
}
public String Name;
public double Balance, Rate;
public int Term, MonthsRemaining;

public AccountTestBond(String Name, Double Balance)
{
    this.Name = Name;
    this.Balance = Balance;
    this.Term = Term;
    this.MonthsRemaining = MonthsRemaining;
    this.Rate = Rate;
}
public void setTermAndRate(int t){
if(t>=0 && t<12)
Rate = 0.005;
else if(t>=12 && t<24)
Rate = 0.010;
else if(t>=24 && t<36)
Rate = 0.015;
else if(t>=36 && t<48)
Rate = 0.020;
else if(t>=48 && t<=60)
Rate = 0.025;
else{
System.out.println("Invalid Term");
t = 0;
}
Term = t;
MonthsRemaining = t;
}
public void earnInterest() {
if (MonthsRemaining > 0) {
Balance += Balance * Rate / 12;
MonthsRemaining--;
System.out.println("Balance: 500000" + Balance);
System.out.println("Rate: 0.5 " + Rate);
System.out.println("Months Remaining: 2 Months " + MonthsRemaining);
} else {
System.out.println("Bond Matured");
}
}

public void displayInfo() {
System.out.println("Name: Arsyad" + Name);
System.out.println("Balance: 500000" + Balance);
System.out.println("Term: 1-11 Months" + Term + " months");
System.out.println("Rate: 0.5" + Rate);
System.out.println("Months Remaining: 2 Months" + MonthsRemaining);
}
}

