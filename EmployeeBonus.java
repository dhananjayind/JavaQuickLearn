public class EmployeeBonus {

    
    double Salary;

    EmployeeBonus(double Salary){
        this.Salary = Salary;
    }

    public void CalculateBonus(){
        System.out.println(" Employee bonus : "+ ( Salary * 0.5));

    }
}

    class Manager extends EmployeeBonus{

        Manager(double Salary){
            super(Salary);
        }
        
        @Override
        public void CalculateBonus(){
        
            System.out.println(" Manager bonus : "+ (Salary * 0.3));
        }

    }

    class Developer extends EmployeeBonus{

        Developer(double Salary){
            super(Salary);
        }
        public void CalculateBonus(){

            System.out.println(" Developer Bonus : " + (Salary * 0.1));
        }
    }

    

 class Company {
    public static void main(String[] args) {
        EmployeeBonus EB = new EmployeeBonus(10000.00);
        EmployeeBonus M = new Manager(20000.00);
        EmployeeBonus D = new Developer(15000.00);

        EB.CalculateBonus();
        M.CalculateBonus();
        D.CalculateBonus();
    }
    
}
