package streams.optimize;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

import streams.employee.Employee;

public class PredicateFunConSupExample {

	public static void main(String[] args) {
		
		List<Employee> list = new Employee().getValues();
		System.out.println(list);
		
		Predicate<Employee> predicate =
	            e -> e.department.equals("IT")
	                 && e.salary > 70000;
	                 

        Function<Employee, String> function = 
        		e -> e.name.toUpperCase();
        		
        Consumer<String> consumer = 
        		System.out::println;
        
        Supplier<String> supplier =
                () -> "Java 8 Stream Processing Completed";
        
        list.stream()
        	.filter(predicate)
        	.map(function)
        	.sorted()
        	.forEach(consumer);
        
        System.out.println(supplier.get());
	}

}
