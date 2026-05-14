import java.util.*;
public class PriorityQueueMaxHeapExample{
public static void main(String[] args){
    //making priority queue as max heap
    //It is a lambda expression which is easy
    PriorityQueue<Integer>pq1=new PriorityQueue<>((a,b)->b-a);
    pq1.offer(38);
    pq1.offer(12);
    pq1.offer(56);
    pq1.offer(90);
    System.out.println(pq1);
    //or u can use this method ie.,Comparator.reverseOrder() method
    PriorityQueue<Integer>pq2=new PriorityQueue<>(Comparator.reverseOrder());
    pq2.offer(38);
    pq2.offer(12);
    pq2.offer(56);
    pq2.offer(90);
    pq2.add(45);
    System.out.println(pq2);
    //Method 3: Creating a custom comparator class
class MyComparator implements Comparator<Integer> {
    @Override
    public int compare(Integer a, Integer b) {
        return b - a; // Descending order (max-heap)
    }
}
PriorityQueue<Integer> pqMax3 = new PriorityQueue<>(new MyComparator()); // Max-heap for Integers

//For other objects:
class Person {
    String name;
    int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

PriorityQueue<Person> pqPeopleByAge = new PriorityQueue<>(Comparator.comparingInt(person -> person.age)); //Min-heap based on age
pqPeopleByAge.offer(new Person("Alice", 25));
pqPeopleByAge.offer(new Person("Bob", 30));
pqPeopleByAge.offer(new Person("Charlie", 20));
pqPeopleByAge.offer(new Person("David", 25));
//System.out.println(pqPeopleByAge);


PriorityQueue<Person> pqPeopleByName = new PriorityQueue<>(Comparator.comparing(person -> person.name)); //Min-heap based on name
pqPeopleByName.offer(new Person("Alice", 25));
pqPeopleByName.offer(new Person("Bob", 30));
pqPeopleByName.offer(new Person("Charlie", 20));
pqPeopleByName.offer(new Person("David", 25));
person firstPersonAlphabetically = pqPeopleByName.poll(); // Get the person with name first alphabetically
System.out.println(firstPersonAlphabetically.name); // Output: Alice
//System.out.println(pqPeopleByName);


}


    
}
