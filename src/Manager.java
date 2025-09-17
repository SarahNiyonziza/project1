public class Manager extends Employee {
        float salary;
    float bonus;
    public Manager(String name,float salary, float bonus) {
        super(name,salary);
        this.salary = salary;
        this.bonus = bonus;
    }



    @Override
    public float CalculateSalary() {
        return salary+bonus;
    }
    public void displayInfo(){
        System.out.println("Salary is "+salary);
   System.out.println("the bonus is "+bonus);
}
}
