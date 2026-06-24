public class Car{

    //Static Method
    public static void start(){
        System.out.println(" Car Started");
    }

    //Satic Method
    public static void stop(){
        System.out.println(" Car Stopped");
    }

    public static void main (String[] args){

    // Calling Static method without creating Object 
        Car.start();
        Car.stop();
    }
}