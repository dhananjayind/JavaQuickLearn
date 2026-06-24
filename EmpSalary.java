public class Salary{
    private double EmpSalary;
    public double getSalary(){
        return EmpSalary;
    }

    public void setSalary(double EmpSalary){
        this.EmpSalary = EmpSalary;
    }


    public static void main(String[] args){
        Salary mySalary= new Salary();
        mySalary.setSalary(10000000000.99);
        System.out.println(mySalary.getSalary());
    }
}