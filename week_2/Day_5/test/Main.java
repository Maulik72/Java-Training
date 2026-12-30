package week_2.Day_5.test;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {
        EmployeeRepository repo = new EmployeeRepository();
        try {
            repo.initTable();
            List<Employee> seedData  = List.of(
                    new Employee(0,"Arv","Engineering",50000),
                    new Employee(0,"Meera","Engineering",72000),
                    new Employee(0,"Rohan","Engineering",45000),
                    new Employee(0,"Diya","HR",48000),
                    new Employee(0,"Kabir","HR",62000)
            );

            runConcurrently(seedData, emp -> {
                System.out.println("Inserting" + emp.name()+ "on" + Thread.currentThread());
                repo.insert(emp.name(),emp.department(),emp.salary());
            });

            List<Employee> allEmployees = repo.findAll();

            List<Employee> eligibleForRise = allEmployees.stream()
                    .filter(e -> e.department().equalsIgnoreCase("Engineering"))
                    .filter(e -> e.salary() < 60000)
                    .sorted(Comparator.comparingDouble(Employee::salary))
                    .map(e -> new Employee(e.id(), e.name(),e.department(),e.salary()*1.10))
                    .toList();

            System.out.println("\n-- Giving 10% rise to Engineering staff under 60,000 ---");

            runConcurrently(eligibleForRise, emp ->{
                System.out.println("updating" + emp.name()+"on"+Thread.currentThread());
                repo.updateSalary(emp.id(),emp.salary());
            });

            System.out.println("\n-- final Employee list---");
            repo.findAll().stream()
                    .sorted(Comparator.comparingInt(Employee::id))
                    .forEach(e -> System.out.printf("%d | %-8s | %-11s | %.2f%n",
                            e.id(),e.name(),e.department(),e.salary()));
        }
        catch (DatabaseException e)
        {
            e.printStackTrace();
        }
    }

    private static <T> void runConcurrently(List<T> items, java.util.function.Consumer<T> task)
    {
        try(ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor())
        {
            List<Future<?>> futures = new ArrayList<>();

            for(T item : items)
            {
                futures.add(executor.submit(() -> task.accept(item)));
            }

            for(Future<?> future : futures)
            {
                future.get();
            }
        }
        catch (InterruptedException e)
        {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Execution was interrupted",e);
        }
        catch (ExecutionException e)
        {
            if(e.getCause() instanceof DatabaseException dbEx)
            {
                throw dbEx;
            }
            throw new RuntimeException("Task failed during Concurrent execution ", e.getCause());
        }
    }
}
