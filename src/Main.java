
public class Main {
    static employee[] employees = new employee[10];

    public static void main(String[] args) {
        employees[0] = new employee("Кирилл Ерёмин Леонидович",2,50000);
        employees[1] = new employee("Кирилл Ефименко Юрьевич",5,70000);
        getallemployeesinfo();
        getmonthsalary();
        getmakssalary();
        getminsalary();
        getmediumsalary();
        getnames();
    }
    public static void getallemployeesinfo() {
        for (employee i: employees){
            if (i != null) {
                System.out.println(i);
            }
        }
    }
    public static void getmonthsalary() {
        int all = 0;
        for (employee i: employees){
            if (i != null) {
                all += i.getSalary();
            }
        }
        System.out.println(all);
    }
    public static void getminsalary() {
        int min = employees[0].getSalary();
        for (employee i: employees){
            if (i != null && min > i.getSalary()) {
                min = i.getSalary();
            }
        }
        System.out.println(min);
    }
    public static void getmakssalary() {
        int maks = employees[0].getSalary();
        for (employee i: employees){
            if (i != null && maks < i.getSalary()) {
                maks = i.getSalary();
            }
        }
        System.out.println(maks);
    }
    public static void getmediumsalary() {
        int all = 0;
        int workers = 0;
        for (employee i: employees){
            if (i != null) {
                all += i.getSalary();
                workers++;
            }
        }
        System.out.println(all / workers);
    }
    public static void getnames(){
        for (employee i: employees){
            if (i != null) {
                System.out.println(i.getFio());
            }
        }

    }
    public static void getlessnuminfo(int v){
        for (employee i: employees){
            if (i != null && i.getSalary() < v) {
                System.out.println(i);
            }
        }

    }
    public static void getabovenuminfo(int v){
        for (employee i: employees){
            if (i != null && i.getSalary() >= v) {
                System.out.println(i);
            }
        }

    }
                                                                 // начало проверки корпусов
    public static void getallemployeesinfo(int v) {
        for (employee i: employees){
            if (i != null && i.getdepartment() == v) {
                System.out.println(i);
            }
        }
    }
    public static void getmonthsalary(int v) {
        int all = 0;
        for (employee i: employees){
            if (i != null && i.getdepartment() == v) {
                all += i.getSalary();
            }
        }
        System.out.println(all);
    }
    public static void getminsalary(int v) {
        int min = employees[0].getSalary();
        for (employee i: employees){
            if (i != null && min > i.getSalary() && i.getdepartment() == v) {
                min = i.getSalary();
            }
        }
        System.out.println(min);
    }
    public static void getmakssalary(int v) {
        int maks = employees[0].getSalary();
        for (employee i: employees){
            if (i != null && maks < i.getSalary() && i.getdepartment() == v) {
                maks = i.getSalary();
            }
        }
        System.out.println(maks);
    }
    public static void getmediumsalary(int v) {
        int all = 0;
        int workers = 0;
        for (employee i: employees){
            if (i != null && i.getdepartment() == v) {
                all += i.getSalary();
                workers++;
            }
        }
        System.out.println(all / workers);
    }
    public static void getnames(int v){
        for (employee i: employees){
            if (i != null && i.getdepartment() == v) {
                System.out.println(i.getFio());
            }
        }

    }
    public static void reincurse(int v, int dep) {
        for (employee i: employees){
            if (i != null && i.getdepartment() == dep) {
                i.setSalary(i.getSalary() / 100 * (v + 100));

            }
        }
    }
                                                                   // конец корпусов
    public static void reincurse(int v) {
        for (employee i: employees){
            if (i != null ) {
                i.setSalary(i.getSalary() / 100 * (v + 100));

            }
        }
    }
}


class employee {
    private String fio;
    private int department;
    private int salary;
    private static int counterid = 1;
    private int id;

    public String getFio(){
        return fio;
    }

    public int getdepartment(){
        return department;
    }
    public void setDepartment(int v){
        if (v >= 1 && v <= 5){
            department = v;
        }
    }

    public int getSalary(){
        return salary;
    }
    public void setSalary(int v){
        salary = v;
    }


    public int getId(){
        return id;
    }

    public employee(String fio, int department, int salary) {
        id = counterid++;
        this.fio = fio;
        this.department = department;
        this.salary = salary;
    }
    @Override
    public String toString() {
        return fio + " " + department + " " + salary + " " + id;
    }

}