package lesson19;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Staff {

    private final String name;
    private final String department;
    private final long salary;

    public Staff(String name, String department, long salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        result = prime * result + ((department == null) ? 0 : department.hashCode());
        result = prime * result + (int) (salary ^ (salary >>> 32));
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Staff other = (Staff) obj;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        if (department == null) {
            if (other.department != null)
                return false;
        } else if (!department.equals(other.department))
            return false;
        if (salary != other.salary)
            return false;
        return true;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public long getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Staff [name=" + name + ", department=" + department + ", salary=" + salary + "]";
    }

    public static void main(String[] args) {
        // Ex1
        List<Staff> list = new ArrayList<>();
        list.add(new Staff("Tra", "IT", 1500));
        list.add(new Staff("Quyen", "HR", 1200));
        list.add(new Staff("Thien", "IT", 2000));
        list.add(new Staff("Phuc", "Tester", 1800));
        list.add(new Staff("Toan", "Tester", 1700));

        // list.sort(
        // Comparator.comparing(Staff::getDepartment).thenComparing(Staff::getSalary,
        // Comparator.reverseOrder()));

        // for (Staff s : list) {
        // System.out.println(s);
        // }
        System.out.println("=== Ban đầu ===");
        list.forEach(System.out::println);

        list.sort(Comparator.comparing(Staff::getSalary, Comparator.reverseOrder()));
        System.out.println("\n=== Lần 1: theo lương giảm dần ===");
        list.forEach(System.out::println);

        list.sort(Comparator.comparing(Staff::getDepartment));
        System.out.println("\n=== Lần 2: theo phòng ban ===");
        list.forEach(System.out::println);
    }

}
