import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String name;
        float salary;
         String info2;
         float workingHours;
         float rate;
        Manager newManager=new Manager("sarah",50000,10000);//Manager salary
        newManager.displayInfo();
        System.out.println( newManager.CalculateSalary());
        Progammer newProgrammer=new Progammer("allan", "developer", 100000,100,20);
     // newManager.displayInfo();
   newProgrammer.CalculateSalary();
   newProgrammer.displayInfo();
     // System.out.println("the total salary is:" newManager.CalculateSalary());
      System.out.println(  newProgrammer.CalculateSalary());
//        System.out.println( "the total salary is:" newProgrammer.displayInfo());
        newProgrammer.displayInfo();
    }

}