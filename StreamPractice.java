import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

class Employee {
        private String name;
        private double salary;

        public Employee(String name, double salary) {
                this.name = name;
                this.salary = salary;
        }

        public String getName() {
                return name;
        }

        public double getSalary() {
                return salary;
        }

        @Override
        public String toString() {
                return "Employee{" +
                                "name='" + name + '\'' +
                                ", salary=" + salary +
                                '}';
        }
}

class EmployeesDepartment {
        private String name;
        private String department; // ✅ Added missing field
        private double salary;

        public EmployeesDepartment(String name, String department, double salary) {
                this.name = name;
                this.department = department;
                this.salary = salary;
        }

        public String getName() {
                return name;
        }

        public String getDepartment() {
                return department;
        } // ✅ Added getter

        public double getSalary() {
                return salary;
        }
}

class Person {
        private String name;
        private int age;

        public Person(String name, int age) {
                this.name = name;
                this.age = age;
        }

        public String getName() {
                return name;
        }

        public int getAge() {
                return age;
        }

        @Override
        public String toString() {
                return "Person{" +
                                "name='" + name + '\'' +
                                ", age=" + age +
                                '}';
        }
}

public class StreamPractice {

        public static void filterEvenNumbers() {
                List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
                List<Integer> evenNumbers = numbers.stream()
                                .filter(n -> n % 2 == 0)
                                .toList();
                System.out.println("Even numbers: " + evenNumbers);
        }

        // • Convert numbers in a list to their squares using mapping.
        public static void convertToSquares() {
                List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
                List<Integer> squares = numbers.stream()
                                .map(n -> n * n) // Returns a stream consisting of the results of applying the given
                                                 // function to the elements of this stream.
                                .toList(); // collects the elements of the stream into a List. It is a terminal
                                           // operation that triggers the processing of the stream and returns a List
                                           // containing the results.
                System.out.println("Squares: " + squares);
        }

        // Square only the even numbers from a list.
        public static void squareEvenNumbers() {
                List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
                List<Integer> squaredEvenNumbers = numbers.stream()
                                .filter(n -> n % 2 == 0)
                                .map(n -> n * n)
                                .toList();
                System.out.println("Squared even numbers: " + squaredEvenNumbers);
        }

        // Find the first number greater than 10 from a list (including sorting if
        // necessary).
        public static void findFirstNumberGreaterThan10() {
                List<Integer> numbers = Arrays.asList(5, 3, 12, 8, 15, 1);
                Integer firstGreaterThan10 = numbers.stream()
                                .filter(n -> n > 10)
                                .findFirst() // Optional<T> findFirst() is a terminal operation that returns an Optional
                                             // describing the first element of this stream, or an empty Optional if the
                                             // stream is empty. The behavior of this operation is explicitly
                                             // nondeterministic; it is free to select any element in the stream. This
                                             // allows for more efficient execution in parallel streams.
                                .orElse(null); // Returns the first element of the stream that matches the given
                                               // predicate, or null if no such element is found.
                System.out.println("First number greater than 10: " + firstGreaterThan10);
        }

        // Calculate the sum or product of all numbers in a list.
        public static void calculateSumOrProduct() {
                List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
                int sum = numbers.stream()
                                .reduce(0, Integer::sum); // Performs a reduction on the elements of this stream,
                                                          // usually used for aggregation operations. The first argument
                                                          // is the identity value for the reduction (in this case, 0
                                                          // for sum), and the second argument is a BinaryOperator that
                                                          // takes two elements and produces a new value (in this case,
                                                          // Integer::sum is a method reference that adds two integers
                                                          // together). The result is the sum of all numbers in the
                                                          // list.
                int product = numbers.stream()
                                .reduce(1, (a, b) -> a * b);
                System.out.println("Sum: " + sum);
                System.out.println("Product: " + product);
        }

        // Find the sum of even numbers only.
        public static void findSumOfEvenNumbers() {
                List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
                int sumOfEvenNumbers = numbers.stream()
                                .filter(n -> n % 2 == 0)
                                .reduce(0, Integer::sum);
                System.out.println("Sum of even numbers: " + sumOfEvenNumbers);
        }

        // Find the maximum number in a list.
        public static void findMaximumNumber() {
                List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
                Integer maxNumber = numbers.stream()
                                .max(Integer::compareTo)
                                .orElse(null);
                System.out.println("Maximum number: " + maxNumber);
        }

        // Calculate the sum of squares of even numbers in a list.
        public static void calculateSumOfSquaresOfEvenNumbers() {
                List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
                int sumOfSquaresOfEvenNumbers = numbers.stream()
                                .filter(n -> n % 2 == 0)
                                .map(n -> n * n)
                                .reduce(0, Integer::sum);
                System.out.println("Sum of squares of even numbers: " + sumOfSquaresOfEvenNumbers);
        }

        // Find all distinct elements or remove duplicates from a list while maintaining
        // order
        public static void findDistinctElements() {
                List<Integer> numbers = Arrays.asList(1, 2, 2, 3, 4, 4, 5);
                List<Integer> distinctNumbers = numbers.stream()
                                .distinct()
                                .toList();
                System.out.println("Distinct numbers: " + distinctNumbers);
        }

        // Find the average of all numbers in a list (using IntStream and average).
        public static void findAverage() {
                List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
                double average = numbers.stream()
                                .mapToInt(Integer::intValue) // where is IntStream coming from? It is a method in the
                                                             // Stream API that
                                                             // converts a Stream of objects (in this case, Integer)
                                                             // into an IntStream,
                                                             // which is a specialized stream for handling primitive int
                                                             // values. This
                                                             // allows us to perform operations like average() directly
                                                             // on the stream of
                                                             // integers.
                                .average()
                                .orElse(0);
                System.out.println("Average: " + average);
        }

        // Sort a list of integers in both ascending and descending order.
        public static void sortNumbers() {
                List<Integer> numbers = Arrays.asList(5, 2, 8, 1, 4);
                List<Integer> sortedAscending = numbers.stream()
                                .sorted()
                                .toList();
                List<Integer> sortedDescending = numbers.stream()
                                .sorted((a, b) -> b.compareTo(a))
                                .toList();
                System.out.println("Sorted ascending: " + sortedAscending);
                System.out.println("Sorted descending: " + sortedDescending);
        }

        // Count how many strings start with a specific letter (e.g., "a").
        public static void countStringsStartingWithA() {
                List<String> strings = Arrays.asList("apple", "banana", "avocado", "grape", "apricot");
                long count = strings.stream()
                                .filter(s -> s.startsWith("a"))
                                .count();

                System.out.println("Count of strings starting with 'a': " + count);
        }

        // Join all strings in a list into a single, comma-separated string (with
        // optional prefix and suffix)
        public static void joinStrings() {
                List<String> strings = Arrays.asList("apple", "banana", "avocado");
                String joinedString = strings.stream()
                                .collect(Collectors.joining(", ", "Fruits: ", "."));
                System.out.println(joinedString);
        }

        // Check if all elements in a list are positive numbers.
        public static void checkAllPositive() {
                List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
                boolean allPositive = numbers.stream()
                                .allMatch(n -> n > 0);
                System.out.println("All numbers are positive: " + allPositive);
        }

        // Flatten a list of lists into a single list.
        public static void flattenListOfLists() {
                List<List<Integer>> listOfLists = Arrays.asList(
                                Arrays.asList(1, 2, 3),
                                Arrays.asList(4, 5),
                                Arrays.asList(6, 7, 8, 9));
                List<Integer> flattenedList = listOfLists.stream()
                                .flatMap(List::stream)
                                .toList();
                System.out.println("Flattened list: " + flattenedList);
        }

        // Find the first non-empty string in a list.
        public static void findFirstNonEmptyString() {
                List<String> strings = Arrays.asList("", " ", "apple", "banana");
                String firstNonEmptyString = strings.stream()
                                .filter(s -> !s.trim().isEmpty())
                                .findFirst()
                                .orElse(null);
                System.out.println("First non-empty string: " + firstNonEmptyString);
        }

        // Find the second highest number (or the nth highest) in a list.
        public static void findSecondHighestNumber() {
                List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
                Integer secondHighest = numbers.stream()
                                .sorted((a, b) -> b.compareTo(a))
                                .skip(1)
                                .findFirst()
                                .orElse(null);
                System.out.println("Second highest number: " + secondHighest);
        }

        // Sort a list of employees by their salary in ascending or descending order.
        // Assuming we have an Employee class with a getSalary() method and a getName()
        // method
        public static void sortEmployeesBySalary() {
                List<Employee> employees = Arrays.asList(
                                new Employee("Alice", 50000),
                                new Employee("Bob", 60000),
                                new Employee("Charlie", 55000));
                List<Employee> sortedBySalaryAsc = employees.stream()
                                .sorted((e1, e2) -> Double.compare(e1.getSalary(), e2.getSalary()))
                                .toList();
                List<Employee> sortedBySalaryDesc = employees.stream()
                                .sorted((e1, e2) -> Double.compare(e2.getSalary(), e1.getSalary()))
                                .toList();
                System.out.println("Employees sorted by salary (ascending): " + sortedBySalaryAsc);
                System.out.println("Employees sorted by salary (descending): " + sortedBySalaryDesc);
        }

        // Calculate the average age of a list of persons, where each person has a name
        // and an age.
        public static void calculateAverageAge() {
                List<Person> persons = Arrays.asList(
                                new Person("Alice", 30),
                                new Person("Bob", 25),
                                new Person("Charlie", 35));
                double averageAge = persons.stream()
                                .mapToInt(Person::getAge)
                                .average()
                                .orElse(0);
                System.out.println("Average age: " + averageAge);
                System.out.println(
                                "================================calculateAverageAge================================");
        }

        // Partition numbers into two separate lists: one for even and one for odd.
        public static void partitionNumbers() {
                List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
                Map<Boolean, List<Integer>> partitionedNumbers = numbers.stream()
                                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
                System.out.println("Even numbers: " + partitionedNumbers.get(true));
                System.out.println("Odd numbers: " + partitionedNumbers.get(false));
                System.out.println("================================partitionNumbers================================");
        }

        // Group a list of words based on their character length.
        public static void groupWordsByLength() {
                List<String> words = Arrays.asList("apple", "banana", "grape", "kiwi", "fig");
                Map<Integer, List<String>> groupedWords = words.stream()
                                .collect(Collectors.groupingBy(String::length));
                System.out.println("Grouped words by length: " + groupedWords);
                System.out.println(
                                "================================groupWordsByLength================================");
        }

        // Count the occurrences of each element in a list.
        public static void countOccurrences() {
                List<String> elements = Arrays.asList("apple", "banana", "apple", "grape", "banana", "fig");
                Map<String, Long> occurrences = elements.stream()
                                .collect(Collectors.groupingBy(e -> e, Collectors.counting()));
                System.out.println("Occurrences of each element: " + occurrences);
                System.out.println("================================countOccurrences================================");
        }

        // Group employees by department and calculate the average salary for each
        // department.
        public static void groupEmployeesByDepartmentAndCalculateAverageSalary() {
                List<EmployeesDepartment> employees = Arrays.asList(
                                new EmployeesDepartment("Alice", "Engineering", 50000), // ✅ department added
                                new EmployeesDepartment("Bob", "Engineering", 60000),
                                new EmployeesDepartment("Charlie", "HR", 55000),
                                new EmployeesDepartment("Diana", "HR", 48000),
                                new EmployeesDepartment("Eve", "Finance", 72000));

                Map<String, Double> averageSalaryByDepartment = employees.stream()
                                .collect(
                                                Collectors.groupingBy(
                                                                EmployeesDepartment::getDepartment, // ✅ group by
                                                                                                    // department, not
                                                                                                    // name
                                                                Collectors.averagingDouble(
                                                                                EmployeesDepartment::getSalary)));

                averageSalaryByDepartment
                                .forEach((dept, avgSalary) -> System.out.printf(
                                                "Department: %-15s | Avg Salary: $%.2f%n", dept,
                                                avgSalary));
                System.out.println(
                                "================================groupEmployeesByDepartmentAndCalculateAverageSalary================================");
        }

        // Find the highest paid employee in each department (using maxBy).
        public static void findHighestPaidEmployeeByDepartment() {
                List<EmployeesDepartment> employees = Arrays.asList(
                                new EmployeesDepartment("Alice", "Engineering", 50000),
                                new EmployeesDepartment("Bob", "Engineering", 60000),
                                new EmployeesDepartment("Charlie", "HR", 55000),
                                new EmployeesDepartment("Diana", "HR", 48000),
                                new EmployeesDepartment("Eve", "Finance", 72000));

                Map<String, EmployeesDepartment> highestPaidByDepartment = employees.stream()
                                .collect(Collectors.groupingBy(
                                                EmployeesDepartment::getDepartment,
                                                Collectors.collectingAndThen(
                                                                Collectors.maxBy((e1, e2) -> Double.compare(
                                                                                e1.getSalary(), e2.getSalary())),
                                                                Optional::get)));

                highestPaidByDepartment.forEach(
                                (dept, emp) -> System.out.printf(
                                                "Department: %-15s | Highest Paid Employee: %s with Salary: $%.2f%n",
                                                dept, emp.getName(), emp.getSalary()));
                System.out.println(
                                "================================findHighestPaidEmployeeByDepartment================================");
        }

        // Find all departments that have more than a specific number of employees
        // (e.g., more than two).
        public static void findDepartmentsWithMoreThanTwoEmployees() {
                List<EmployeesDepartment> employees = Arrays.asList(
                                new EmployeesDepartment("Alice", "Engineering", 50000),
                                new EmployeesDepartment("Bob", "Engineering", 60000),
                                new EmployeesDepartment("Charlie", "HR", 55000),
                                new EmployeesDepartment("Diana", "HR", 48000),
                                new EmployeesDepartment("Eve", "Finance", 72000),
                                new EmployeesDepartment("Frank", "Finance", 68000));

                Map<String, Long> employeeCountByDepartment = employees.stream()
                                .collect(Collectors.groupingBy(EmployeesDepartment::getDepartment,
                                                Collectors.counting()));

                List<String> departmentsWithMoreThanTwoEmployees = employeeCountByDepartment.entrySet().stream()
                                .filter(entry -> entry.getValue() >= 2)
                                .map(Map.Entry::getKey)
                                .toList();

                System.out.println("Departments with more than two employees: " + departmentsWithMoreThanTwoEmployees);
                System.out.println(
                                "================================findDepartmentsWithMoreThanTwoEmployees================================");
        }

        // Identify the department with the highest average salary.
        public static void findDepartmentWithHighestAverageSalary() {
                List<EmployeesDepartment> employees = Arrays.asList(
                                new EmployeesDepartment("Alice", "Engineering", 50000),
                                new EmployeesDepartment("Bob", "Engineering", 72000),
                                new EmployeesDepartment("Charlie", "HR", 55000),
                                new EmployeesDepartment("Diana", "HR", 48000),
                                new EmployeesDepartment("Eve", "Finance", 72000),
                                new EmployeesDepartment("Frank", "Finance", 68000));

                Map<String, Double> averageSalaryByDepartment = employees.stream()
                                .collect(Collectors.groupingBy(
                                                EmployeesDepartment::getDepartment,
                                                Collectors.averagingDouble(EmployeesDepartment::getSalary)));

                String departmentWithHighestAverageSalary = averageSalaryByDepartment.entrySet().stream()
                                .max(Map.Entry.comparingByValue())
                                .map(Map.Entry::getKey)
                                .orElse(null);

                System.out.println("Department with the highest average salary: " + departmentWithHighestAverageSalary);
                System.out.println(
                                "================================findDepartmentWithHighestAverageSalary================================");
        }

        // Find the most frequent character inside a string.
        public static void findMostFrequentCharacter() {
                String input = "hello world";
                Map<Character, Long> frequencyMap = input.chars()
                                .mapToObj(c -> (char) c)
                                .collect(Collectors.groupingBy(c -> c, Collectors.counting()));

                Optional<Map.Entry<Character, Long>> mostFrequentCharacter = frequencyMap.entrySet().stream()
                                .max(Map.Entry.comparingByValue());

                mostFrequentCharacter
                                .ifPresent(entry -> System.out.println("Most frequent character: '" + entry.getKey() +
                                                "' with frequency: " + entry.getValue()));
        }

        // Find the first non-repeating character in a string while maintaining
        // insertion order.
        public static void findFirstNonRepeatingCharacter() {
                String input = "swiss";
                Map<Character, Long> frequencyMap = input.chars()
                                .mapToObj(c -> (char) c)
                                .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()));

                Optional<Character> firstNonRepeatingCharacter = frequencyMap.entrySet().stream()
                                .filter(entry -> entry.getValue() == 1)
                                .map(Map.Entry::getKey)
                                .findFirst();

                firstNonRepeatingCharacter
                                .ifPresent(c -> System.out.println("First non-repeating character: '" + c + "'"));
                System.out.println(
                                "================================findFirstNonRepeatingCharacter================================");
        }

        // Hard Level (Parts 1 & 2)
        // Find the most common first letter among all employee names in a list.
        public static void findMostCommonFirstLetterAmongEmployeeNames() {
                List<Employee> employees = Arrays.asList(
                                new Employee("Alice", 50000),
                                new Employee("Bob", 60000),
                                new Employee("Charlie", 55000),
                                new Employee("David", 48000),
                                new Employee("Eve", 72000));

                Map<Character, Long> firstLetterFrequency = employees.stream()
                                .map(Employee::getName)
                                .filter(name -> !name.isEmpty())
                                .map(name -> name.charAt(0))
                                .collect(Collectors.groupingBy(c -> c, Collectors.counting()));

                Optional<Map.Entry<Character, Long>> mostCommonFirstLetter = firstLetterFrequency.entrySet().stream()
                                .max(Map.Entry.comparingByValue());

                mostCommonFirstLetter.ifPresent(
                                entry -> System.out.println("Most common first letter among employee names: '" +
                                                entry.getKey() + "' with frequency: " + entry.getValue()));
        }

        // Compute the average of every three-element sliding window in a list.
        public static void computeAverageOfSlidingWindow() {
                List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
                List<Double> slidingWindowAverages = numbers.stream()
                                .collect(Collectors.collectingAndThen(Collectors.toList(), list -> {
                                        return IntStream.range(0, list.size() - 2)
                                                        .mapToDouble(i -> (list.get(i) + list.get(i + 1)
                                                                        + list.get(i + 2)) / 3.0)
                                                        .boxed()
                                                        .toList();
                                })); // fix the error here, it is because we need to import IntStream and also we
                                     // need to use boxed() to convert the primitive double stream to a stream of
                                     // Double objects before collecting it into a list.
                System.out.println("Averages of three-element sliding windows: " + slidingWindowAverages);
        }

        // Find the longest word in a sentence while ignoring case and punctuation.
        public static void findLongestWordInSentence() {
                String sentence = "Hello, world! This is a test.";
                String longestWord = Arrays.stream(sentence.split("\\W+"))
                                .filter(word -> !word.isEmpty())
                                .max((w1, w2) -> Integer.compare(w1.length(), w2.length()))
                                .orElse(null);
                System.out.println("Longest word in the sentence: " + longestWord);
        }

        // • Find the top three most frequent words in a paragraph, accounting for edge
        // cases like ties in frequency.
        public static void findTopThreeMostFrequentWords() {
                String paragraph = "This is a test. This test is only a test.";
                Map<String, Long> wordFrequency = Arrays.stream(paragraph.toLowerCase().split("\\W+"))
                                .filter(word -> !word.isEmpty())
                                .collect(Collectors.groupingBy(w -> w, Collectors.counting()));

                List<Map.Entry<String, Long>> topThreeWords = wordFrequency.entrySet().stream()
                                .sorted((e1, e2) -> Long.compare(e2.getValue(), e1.getValue()))
                                .limit(3)
                                .toList();

                System.out.println("Top three most frequent words:");
                topThreeWords.forEach(
                                entry -> System.out.println(
                                                "Word: '" + entry.getKey() + "' | Frequency: " + entry.getValue()));
        }

        // • Reverse each word in a sentence using streams (with or without
        // StringBuilder).
        public static void reverseEachWordInSentence() {
                String sentence = "Hello world";
                String reversedSentence = Arrays.stream(sentence.split(" "))
                                .map(word -> new StringBuilder(word).reverse().toString())
                                .collect(Collectors.joining(" "));
                System.out.println("Reversed sentence: " + reversedSentence);
        }

        // • Categorize employees into salary ranges (e.g., low, medium, high) when the
        // range is not a field in the entity.
        public static void categorizeEmployeesIntoSalaryRanges() {
                List<Employee> employees = Arrays.asList(
                                new Employee("Alice", 50000),
                                new Employee("Bob", 60000),
                                new Employee("Charlie", 55000),
                                new Employee("David", 48000),
                                new Employee("Eve", 72000));

                Map<String, List<Employee>> categorizedEmployees = employees.stream()
                                .collect(Collectors.groupingBy(e -> {
                                        if (e.getSalary() < 50000) {
                                                return "Low";
                                        } else if (e.getSalary() < 70000) {
                                                return "Medium";
                                        } else {
                                                return "High";
                                        }
                                }));

                categorizedEmployees.forEach((range, empList) -> {
                        System.out.println(range + " Salary Range:");
                        empList.forEach(emp -> System.out
                                        .println(" - " + emp.getName() + " with Salary: $" + emp.getSalary()));
                });
        }

        // Find employees who have worked in three or more departments based on work
        // records.
        public static void findEmployeesInThreeOrMoreDepartments() {
                // This is a placeholder implementation since we don't have actual work records
                // or a data structure for it.
                // In a real scenario, you would have a list of employee records with their
                // department history, and you would
                // filter those records to find employees who have worked in three or more
                // departments.
                System.out.println(
                                "This method is a placeholder and requires actual employee work records to implement.");
        }

        public static void main(String[] args) {
                filterEvenNumbers();
                convertToSquares();
                squareEvenNumbers();
                findFirstNumberGreaterThan10();
                calculateSumOrProduct();
                findSumOfEvenNumbers();
                findMaximumNumber();
                calculateSumOfSquaresOfEvenNumbers();
                findDistinctElements();
                findAverage();
                sortNumbers();
                countStringsStartingWithA();
                joinStrings();
                checkAllPositive();
                flattenListOfLists();
                findFirstNonEmptyString();
                findSecondHighestNumber();
                sortEmployeesBySalary();
                // calculateAverageAge();
                partitionNumbers();
                groupWordsByLength();
                countOccurrences();
                groupEmployeesByDepartmentAndCalculateAverageSalary();
                findHighestPaidEmployeeByDepartment();
                findDepartmentsWithMoreThanTwoEmployees();
                findDepartmentWithHighestAverageSalary();

        }
}
