package day7;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class EmployeeStream {
    public static List<Employee> initializeData() {
        List<Employee> employees = new ArrayList<Employee>();
        employees.add(new Employee(1, "DS", 10000, "IT", Set.of("Java", "C++")));
        employees.add(new Employee(3, "AS", 20000, "IT", Set.of("Python", "C++")));
        employees.add(new Employee(2, "ABC", 30000, "ITS", Set.of("Perl", "C++")));
        employees.add(new Employee(4, "PQR", 40000, "ITS", Set.of("Java", "Python")));
        employees.add(new Employee(5, "MNO", 50000, "IT", Set.of("Java", "Python")));
        return employees;
    }

    public static void main(String[] args) {
        List<Employee> lst = initializeData();
        Stream<Employee> stream = lst.stream();

        System.out.println("----------Remove-----------");
        lst.removeIf((emp) -> emp.getEmpid() == 5);
        lst.forEach(System.out::println);
        
        System.out.println("----------Add-----------");
        lst.add(new Employee(5, "MNO", 50000, "IT", Set.of("Java", "Python")));
        lst.forEach(System.out::println);

        System.out.println("-----------Update-----------");
        stream.filter((emp) -> emp.getEmpid() == 5).findFirst().ifPresent((emp) -> emp.setName("MMM"));
        stream = lst.stream();
        stream.forEach(System.out::println);

        System.out.println("------------Filter by skill---------------");
        stream = lst.stream();
        Predicate<Employee> bySkills = (emp) -> emp.getSkills().contains("Java");
        stream.filter(bySkills).forEach(System.out::println);

        System.out.println("------------Filter by salary---------------");
        stream = lst.stream();
        Predicate<Employee> bySalary = (emp) -> emp.getSalary() > 10000 && emp.getSalary() < 50000;
        stream.filter(bySalary).forEach(System.out::println);

        System.out.println("------------Group by department---------------");
        stream = lst.stream();
        Map<String, List<Employee>> byDeptList = stream.collect(Collectors.groupingBy(Employee::getDepartment));
        byDeptList.forEach((k, v) -> System.out.println(k + ": " + v));

        System.out.println("------------Spending by department---------------");
        stream = lst.stream();
        Map<String, Double> spending = stream.collect(Collectors.groupingBy(Employee::getDepartment, Collectors.summingDouble(Employee::getSalary)));
        spending.forEach((k, v) -> System.out.println(k + ": " + v));

        System.out.println("-----Sorting by id------");
        stream = lst.stream();
        stream.sorted().forEach(System.out::println);

        System.out.println("--------Sorting by name -----------");
        stream = lst.stream();
        Comparator<Employee> byname = Comparator.comparing(Employee::getName);
        stream.sorted(byname).forEach(System.out::println);

        System.out.println("Min salary");
        stream = lst.stream();
        Optional<Employee> min = stream.min(Comparator.comparing(Employee::getSalary));
        min.ifPresent(System.out::println);

        System.out.println("Max salary");
        stream = lst.stream();
        Optional<Employee> max = stream.max(Comparator.comparing(Employee::getSalary));
        max.ifPresent(System.out::println);

        System.out.println("Average salary");
        stream = lst.stream();
        OptionalDouble avg = stream.mapToDouble(Employee::getSalary).average();
        avg.ifPresent(System.out::println);

    }
}
