import java.util.Scanner;
 public class LabTask3 {
     public static void main(String[] args) {
Scanner console = new Scanner(System.in);
     int SECRET = 11;
     double RATE = 12.50;
  int num1;
  int num2;
  int newNum;
  String name;
  double hoursWorked;
  double wages;
System.out.print("Enter first integer ");
num1 = console.nextInt();

System.out.print("Enter the second integer ");
num2 = console.nextInt();
  System.out.print("value of num1 = " + num1 + " value of num2 = " + num2);

   newNum = (num1 * 2) + num2;
   System.out.print(" newNum = " + newNum);

   newNum = newNum + SECRET;
   System.out.println(" newNum's value after adding SECRET =  " + newNum);

System.out.print("Enter your last name: ");
    name = console.next();

System.out.println("How many hours have you worked? (Enter a decimal number between 0 and 70) ");
     hoursWorked = console.nextDouble();

     wages = RATE * hoursWorked;

System.out.println(" Name: " + name);
System.out.println(" Pay Rate: $" + RATE);
System.out.println(" Hours Worked: " + hoursWorked);
System.out.print(" Salary: $" + wages);
  }
}



