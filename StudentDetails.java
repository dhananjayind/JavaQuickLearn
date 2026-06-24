class StudentDetails {

    //Instance Variable
    String Student_Name = "Dhananjay";
    int Age = 30;
    float Marks = 85.0f;

    //Method
    public void display(){
        System.out.println("Student Name : " + Student_Name);
        System.out.println(" Age : " + Age);
        System.out.println(" Marks : " + Marks);
    }

    //Main 
    public static void main(String[] args){

    //Object Creation
    StudentDetails SD = new StudentDetails();

    // Calling method
    SD.display();
        
    }
}