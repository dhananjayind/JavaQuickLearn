public class Area{
    //int RectangleArea = 0;

    Area( int Length, int width){
        int RectangleArea = Length * width;
        System.out.println(" Rectangel " + RectangleArea);
    }


    public static void main(String[] args){
        Area a=new Area(5,10);

    }
}