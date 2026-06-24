import java.util.*;

public class AreaCalculator {

    public void Area(double radius){

        
        double CircleArea = Math.PI * radius * radius;
        System.out.println("Circle Area : " +CircleArea );

    }
    public void Area(double Length, double width){
        
        double RectangleArea = Length*width;
        System.out.println(" Rectangle Area : "+ RectangleArea);
    }
    public void Area(int side){
        
        int SquareArea = side * side;
        System.out.println(" Square Area : " + SquareArea);
    }
    public void Area(double base, double height,  boolean triangle){

        double triangleArea = 0.5 * base * height;
        System.out.println(" Triangle Area : " + triangleArea);
    }
    
    
    public static void main(String[] args){
        AreaCalculator AC = new AreaCalculator();
        AC.Area(6);
        AC.Area(3.5);
        AC.Area(13.4, 14.5);
        AC.Area(10, 25, true);
    }
}
