class Employee {
    private int e_id;
    private int e_salary;
    private String e_name, dsg;

    public Employee(int e_id, String e_name, int e_salary, String dsg) {
        this.e_id = e_id;
        this.e_salary = e_salary;
        this.e_name = e_name;
        this.dsg = dsg;
    }

    // Protected method to allow access in child classes
    protected String getDetails() {
        return e_id + " " + e_name + " " + e_salary + " " + dsg;
    }

    protected int getSalary() {
        return e_salary;
    }

    public void calculateSalary() {
        System.out.println(e_salary);
    }

    public void display() {
        System.out.println(getDetails());
    }
}

class Manager extends Employee {
    private int bonus;

    public Manager(int e_id, String e_name, int e_salary, String dsg, int bonus) {
        super(e_id, e_name, e_salary, dsg);
        this.bonus = bonus;
    }

    public void calculateSalary() {
        System.out.println(super.getSalary() + this.bonus);
    }

    public void display() {
        System.out.println(super.getDetails() + " Bonus: " + this.bonus);
    }
}

class Salesmen extends Employee {
    private int incentive;

    public Salesmen(int e_id, String e_name, int e_salary, String dsg, int incentive) {
        super(e_id, e_name, e_salary, dsg);
        this.incentive = incentive;
    }

    public void calculateSalary() {
        System.out.println(super.getSalary() + this.incentive);
    }

    public void display() {
        System.out.println(super.getDetails() + " Incentive: " + this.incentive);
    }
}

class Sample {
    public static void main(String args[]) {
        Employee[] emp = new Employee[5];
        emp[0] = new Manager(001, "Pratik", 1000000, "Manager", 50000);
        emp[1] = new Salesmen(002, "Om", 15000000, "Salesmen", 50000);
        emp[2] = new Employee(003, "Aditya", 210000, "Employee");
        emp[3] = new Manager(004, "Anurag", 16000000, "Manager", 50000);
        emp[4] = new Salesmen(005, "Rohan", 110000, "Salesmen", 50000);

        for (int i = 0; i < 5; i++) {
            emp[i].calculateSalary();
        }
        for (int i = 0; i < 5; i++) {
            emp[i].display();
        }
    }
}
