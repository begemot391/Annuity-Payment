//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Calculate paymentCalc = new Calculate();
//        paymentCalc.creditCalculate( 1, 1_000_000_000, 9.99);

        System.out.println( paymentCalc.creditCalculate( 1, 1_000_000, 9.99) );
        System.out.println( paymentCalc.creditCalculate( 2, 1_000_000, 9.99) );
        System.out.println( paymentCalc.creditCalculate( 3, 1_000_000, 9.99) );

    }
}