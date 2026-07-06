import java.util.*;

public class list {
    public static void main(String[] args) {

        // Creating a List
        List<String> list = new ArrayList<>();

        // add(E element)
        list.add("Apple");
        list.add("Banana");
        list.add("Mango");
        System.out.println("After add(): " + list);

        // add(index, element)
        list.add(1, "Orange");
        System.out.println("After add(index, element): " + list);

        // size()
        System.out.println("Size: " + list.size());

        // get(index)
        System.out.println("Element at index 2: " + list.get(2));

        // set(index, element)
        list.set(2, "Grapes");
        System.out.println("After set(): " + list);

        // contains(Object)
        System.out.println("Contains Banana? " + list.contains("Banana"));

        // indexOf(Object)
        System.out.println("Index of Banana: " + list.indexOf("Banana"));

        // lastIndexOf(Object)
        list.add("Banana");
        System.out.println("After adding Banana again: " + list);
        System.out.println("Last index of Banana: " + list.lastIndexOf("Banana"));

        // remove(index)
        list.remove(1);
        System.out.println("After remove(index): " + list);

        // remove(Object)
        list.remove("Banana");
        System.out.println("After remove(Object): " + list);

        // isEmpty()
        System.out.println("Is list empty? " + list.isEmpty());

        // addAll(Collection)
        List<String> list2 = new ArrayList<>();
        list2.add("Kiwi");
        list2.add("Pineapple");

        list.addAll(list2);
        System.out.println("After addAll(): " + list);

        // containsAll(Collection)
        System.out.println("Contains all list2 elements? " + list.containsAll(list2));

        // removeAll(Collection)
        list.removeAll(list2);
        System.out.println("After removeAll(): " + list);

        // retainAll(Collection)
        List<String> list3 = new ArrayList<>();
        list3.add("Apple");
        list3.add("Mango");

        list.retainAll(list3);
        System.out.println("After retainAll(): " + list);

        // iterator()
        System.out.print("Using Iterator: ");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        // forEach()
        System.out.print("Using forEach(): ");
        list.forEach(item -> System.out.print(item + " "));
        System.out.println();

        // toArray()
        Object[] arr = list.toArray();
        System.out.println("Array: " + Arrays.toString(arr));

        // subList(from, to)
        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Mango");
        fruits.add("Kiwi");

        System.out.println("Original List: " + fruits);
        System.out.println("SubList(1,4): " + fruits.subList(1, 4));

        // clear()
        list.clear();
        System.out.println("After clear(): " + list);

        // equals()
        List<String> a = new ArrayList<>();
        a.add("A");
        a.add("B");

        List<String> b = new ArrayList<>();
        b.add("A");
        b.add("B");

        System.out.println("a.equals(b): " + a.equals(b));

        // hashCode()
        System.out.println("HashCode of a: " + a.hashCode());

        // sort()
        List<Integer> numbers = new ArrayList<>();
        numbers.add(40);
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);

        Collections.sort(numbers);
        System.out.println("Sorted List: " + numbers);

        // replaceAll()
        numbers.replaceAll(n -> n * 2);
        System.out.println("After replaceAll(): " + numbers);

        // sort() with Comparator
        numbers.sort(Comparator.reverseOrder());
        System.out.println("Reverse Sorted: " + numbers);

        // Spliterator
        System.out.print("Using Spliterator: ");
        Spliterator<Integer> sp = numbers.spliterator();
        sp.forEachRemaining(System.out::println);
    }
}