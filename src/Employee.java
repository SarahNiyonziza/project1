public abstract class Employee {
   protected String name;
    String info;
    float salary;
    public Employee(String name, float salary) {
        this.name = name;

        this.salary = salary;
    }
        public abstract float CalculateSalary();
        public abstract void displayInfo();
    }

