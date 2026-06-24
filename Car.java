class Vehicle{
    public void Wheel(){
        System.out.println(" Two");
    }


}

class car extends Vehicle{
    public static void main(String[] args){
        car c= new car();
        Vehicle v= new Vehicle();
        v.Wheel();
        c.Wheel();
    }
}