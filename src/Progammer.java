

public class Progammer extends Employee {

    float workingHours;
    float rate;
     Progammer(String name, String info2, float salary, float workingHours, float rate) {
         super(name,salary);
        this.name = name;
        this.salary = salary;
        this.workingHours = workingHours;
        this.rate = rate;



         }
         @Override

         public float CalculateSalary() {
             return workingHours * rate;
         }
         public void displayInfo(){
             System.out.println("Salary of programmer diane is: "+salary);
             System.out.println("When he work this hours: "+workingHours);



         }
}

