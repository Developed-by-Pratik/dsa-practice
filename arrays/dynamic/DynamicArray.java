package arrays.dynamic;

import java.util.ArrayList;

public class DynamicArray {

    public static void main(String[] args) {
        // ArrayList is a resizable array; it grows its capacity as needed.
        ArrayList<Integer> list = new ArrayList<>();

        // Appending is O(1) amortized; occasionally resizing makes one add O(n).
        list.add(10);
        list.add(20);
        list.add(30);

        // Reading by index is O(1).
        System.out.println("1 : " + list.get(0));
        System.out.println("2 : " + list.get(1));
        System.out.println("3 : " + list.get(2));
        System.out.println("List : " + list);

        // An invalid index throws IndexOutOfBoundsException.
        // System.out.println("Unknown : " + list.get(100));

        // Replacing an existing element is O(1); set returns the old value.
        System.out.println("Update 100 : old value " + list.set(0, 100));
        System.out.println("Update 200 : old value " + list.set(1, 200));
        System.out.println("Update 300 : old value " + list.set(2, 300));
        System.out.println("List : " + list);

        // Getting the number of elements is O(1).
        System.out.println("List Size : " + list.size());

        // Removing the last element is O(1); removing elsewhere is O(n)
        // because later elements have to shift left.
        System.out.println("Removed : " + list.remove(2));
        System.out.println("List : " + list);

        // contains and indexOf search from the beginning, so each is O(n).
        System.out.println("Contains 200 : " + list.contains(200));
        System.out.println("Index of 200 : " + list.indexOf(200));

        // Inserting at an index is O(n) because elements may need to shift right.
        list.add(1, 150);
        System.out.println("After inserting 150 at index 1 : " + list);

        // remove(Object) searches for the value and shifts later elements: O(n).
        System.out.println("Removed value : " + list.remove(Integer.valueOf(150)));
        System.out.println("List : " + list);

        // Traversing all elements takes O(n).
        System.out.print("Elements : ");
        for (int value : list) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}
