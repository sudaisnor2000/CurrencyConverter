public class CurrencyConverter {

    private final double USD_TO_INR = 83.0;
    private final double INR_TO_USD = 0.012;

    public double convertUsdToInr(double amount) {

        return amount * USD_TO_INR;
    }

    public double convertInrToUsd(double amount) {

        return amount * INR_TO_USD;
    }
}