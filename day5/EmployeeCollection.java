package day5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class EmployeeCollection {
    public static List<Employee> initializeData() {
        List<Employee> employees = new ArrayList<Employee>();
        employees.add(new Employee(1, "DS", 10000, Set.of("Java", "C++")));
        employees.add(new Employee(3, "AS", 20000, Set.of("Python", "C++")));
        employees.add(new Employee(2, "ABC", 30000, Set.of("Perl", "C++")));
        employees.add(new Employee(4, "PQR", 40000, Set.of("Java", "Python")));
        employees.add(new Employee(5, "MNO", 50000, Set.of("Java", "Python")));
        return employees;
    }

    public static void printList(List<Employee> emplist) {
        for (Employee e : emplist) {
            System.out.println(e);
        }
    }

    public static void addEmployee(List<Employee> emplist, Employee emp) {
        Boolean exists = false;
        for (Employee e : emplist) {
            if (e.getEmpid() == emp.getEmpid()) {
                exists = true;
                System.out.println("Duplicate Employee ID");
                break;
            }
        }
        if (!exists) {
            emplist.add(emp);
        }
    }

    public static void removeEmployee(List<Employee> emplist, Employee emp){
        Iterator<Employee> it = emplist.iterator();
        boolean exists = false;
        while (it.hasNext()) {
            Employee e = it.next();
            if(e.getEmpid() == emp.getEmpid()){
                exists = true;
                it.remove();
                break;
            }
        }
        if(!exists){
            System.out.println("Employee Not found");
        }        
    }

    public static List<Employee> filterBySkills(List<Employee> emplist, String skill){
        List<Employee> filtered = new ArrayList<Employee>();
        for(Employee e : emplist){
            if(e.getSkills().contains(skill)){
                filtered.add(e);
            }
        }
        return filtered;
    }
     
    public static Map<Integer, Double> getSalarymap(List<Employee> emplist){
        Map<Integer,Double> salMap = new TreeMap<Integer, Double>();
        for(Employee e: emplist){
            salMap.put(e.getEmpid(), e.getSalary());
        }
        return salMap;
    }

    public static void main(String[] args) {
        List<Employee> emplist = initializeData();
        System.out.println("----------------Initial list----------------");
        printList(emplist);
        System.out.println("----------------Adding employee-------------");
        addEmployee(emplist, new Employee(4, "XYZ", 20000, Set.of("Java", "python")));
        printList(emplist);
        System.out.println("---------------Removing employee------------");
        removeEmployee(emplist, new Employee(5, "MNO", 50000, Set.of("Java", "Python")));
        printList(emplist);
        System.out.println("---------------Filter by skills-------------");
        List<Employee> bySkill = filterBySkills(emplist, "Java");
        printList(bySkill);

        System.out.println("--------------Map by Id and salary----------");
        Map<Integer,Double> salMap = getSalarymap(emplist);
        System.out.println(salMap);
        
        System.out.println("----------------Sort by Id-----------------");
        Collections.sort(emplist);
        printList(emplist);

        System.out.println("---------------Sort by Name----------------");
        Collections.sort(emplist, new NameComparator());
        printList(emplist);

        System.out.println("---------------Search by Name----------------");
        int index = Collections.binarySearch(emplist, new Employee(0, "DS", 0, null), new NameComparator());
        System.out.println("Found at : " + index);
        
        System.out.println("--------------Sort by Salary---------------");
        Collections.sort(emplist, new SalaryComparator());
        printList(emplist);

        System.out.println("---------------Search by Salary----------------");
        index = Collections.binarySearch(emplist, new Employee(0, null, 30000, null), new SalaryComparator());
        System.out.println("Found at : " + index);
        
        System.out.println("----------Employee with Min salary---------");
        Employee minSal = Collections.min(emplist, new SalaryComparator());
        System.out.println( minSal);

        System.out.println("----------Employee with Max salary----------" );
        Employee maxSal = Collections.max(emplist,new SalaryComparator());
        System.out.println(maxSal);
        
    }
}
