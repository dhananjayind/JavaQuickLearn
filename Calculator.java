public class Calculator {
    public void add(int Num1, int Num2, int Num3){

        System.out.println("Adding Result" + (Num1+Num2+Num3));

    }

    public void subtract(int Num1, int Num2){
        System.out.println(" Subtracting Result " + (Num1 - Num2));
    }

    public void division(int Num1, int Num2){
        System.out.println("Division Result" + (Num1/Num2));
    }

    public void multiplication(int Num1, int Num2){
        System.out.println( " Multiplication Result" + (Num1*Num2));
    }

    public static void main(String[] args) {
        Calculator cal = new Calculator();
        cal.add(10, 11, 12);
        cal.subtract(10, 5);
        cal.division(10, 5);
        cal.multiplication(10, 3);
    }
}
