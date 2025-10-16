package day6;

public class Teacher extends Person{
    public int Salary;
    public Teacher( String name, int age, String address, int Salary) {
        super( name, age, address);
        this.Salary = Salary;
    }


    public int getSalary() {
        return Salary;
    }

    public void setSalary(int Salary) {
        this.Salary = Salary;
    }

@Override
    public void display() {
        super.display();
        System.out.println("Salary: " + Salary);
    }
}
