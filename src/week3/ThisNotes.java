package week3;
class Employee{
    int id;

    public Employee(int id) {
        this.id = id;
    }
    void callAnotherMethod(){
        this.callAnotherMethod();
    }
    void callMethod(){
        System.out.println("calling method");
    }
}

public class ThisNotes {
    public static void main(String[] args){
        Employee obj = new Employee(123);

    }
}
