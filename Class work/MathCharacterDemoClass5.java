public class MathCharacterDemoClass5 {
    public static void main(String[] args){
        // 1. Math Functions:
        System.out.println("\n======= Math Functions =======");

        int a = 10;
        int b = 3;

        System.out.println("Maximum: " + Math.max(a, b));
        System.out.println("Minimum: " + Math.min(a, b));
        System.out.println("Power (10^3): " + Math.pow(a, b));
        System.out.println("Square Root of 25: " + Math.sqrt(25));
        System.out.println("Absolute Value of -5: " + Math.abs(-5));
        System.out.println("Ceiling of 2.5: " + Math.ceil(2.5));
        System.out.println("Floor of 2.8: " + Math.floor(2.5));
        System.out.println("Round of 2.6: " + Math.round(2.5));
        System.out.println("Random Number: " + Math.random());
        System.out.println("Random Number: " + Math.random() * 10);
        System.out.println("Random Number: " + Math.random() * 100);
        System.out.println("Random Number: " + Math.random() * 1000);
        int randomNumber2 = (int)(Math.random() * 6) + 1;
        System.out.println("Random Number: " + randomNumber2);

        // Scientific Calculations:
        System.out.println("\n====== Scientific Calculations ======");
        double pi = Math.PI;
        System.out.println("Value of pi: " + pi);
        double e = Math.E;
        System.out.println("Value of e: " + e);

        // 2. Character Functions:
        System.out.println("\n====== Character Functions ======");
        
        char c0 = 'A';
        char c1 ='a';
        char c2 = '5';
        char c3 = ' ';
        char c4 = '\n';
        char c5 = '\t';

        System.out.println("isLetter: " + Character.isLetter(c0));
        System.out.println("isDigit: " + Character.isDigit(c2));
        System.out.println("isLetterOrDigit: " + Character.isLetterOrDigit(c2));
        System.out.println("isWhitespace: " + Character.isWhitespace(c3));
        System.out.println("isWhitespace: " + Character.isWhitespace(c4));
        System.out.println("isWhitespace: " + Character.isWhitespace(c5));
        System.out.println("isUpperCase: " + Character.isUpperCase(c0));
        System.out.println("isLowerCase: " + Character.isLowerCase(c1));
        System.out.println("toLowerCase: " + Character.toLowerCase(c0));
        System.out.println("toUpperCase: " + Character.toUpperCase(c1));
        System.out.println("NumericValue: " + Character.getNumericValue(c2));
        System.out.println("Compare A and a: " + Character.compare(c0, c1));
        System.out.println("Unicode of A: " + (int)c0);
        System.out.println("Unicode of a: " + (int)c1);
        System.out.println("unicode of A - a: " + ((int)c0 - (int)c1));
        
    }
}
