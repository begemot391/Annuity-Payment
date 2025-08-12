public class Calculate {

    public int creditCalculate( int calcPeriod, int amountCredit, double percentCredit ){

        double monthPercentRate = percentCredit / 12 / 100;
        int monthCredit = calcPeriod * 12;
        double annCoefficient = ( monthPercentRate *  Math.pow( 1 + monthPercentRate, monthCredit ) ) / ( Math.pow( 1 + monthPercentRate, monthCredit ) - 1 );
        int annPayment = ( int ) (amountCredit * annCoefficient);

        return annPayment;
    }
}
