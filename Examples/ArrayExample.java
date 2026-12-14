class ArrayExample {
    public static void main(String[] args) {

        // Declaration
        int numbers[];

        // Creation
        numbers = new int[5];

        System.out.println("Array created successfully");
    }
}

/*
class ArrayExample {
    public static void main(String[] args) {

        int numbers[] = {10, 20, 30, 40};

        System.out.println(numbers[0]);
        System.out.println(numbers[1]);
        System.out.println(numbers[2]);
        System.out.println(numbers[3]);
    }
}
*/

/*
class ArrayExample {
    public static void main(String[] args) {

        int numbers[] = new int[3];

        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 30;

        System.out.println(numbers[0]);
        System.out.println(numbers[1]);
        System.out.println(numbers[2]);
    }
}
*/

/*
class ArrayExample {
    public static void main(String[] args) {

        int marks[] = {75, 80, 92};

        // Accessing elements
        System.out.println("First mark: " + marks[0]);

        // Updating an element
        marks[1] = 85;

        System.out.println("Updated second mark: " + marks[1]);

        // Array length
        System.out.println("Array length: " + marks.length);
    }
}
*/

/* Classic For Loop
class ArrayExample {
    public static void main(String[] args) {

        int numbers[] = {10, 20, 30, 40};

        for (int i = 0; i < numbers.length; i++) {

            System.out.println(numbers[i]);

        }
    }
}
*/

/* For Each
class ArrayExample {
    public static void main(String[] args) {

        int numbers[] = {10, 20, 30, 40};

        for (int n : numbers) {

            System.out.println(n);

        }
    }
}
*/

/* 2D Array
class ArrayExample {
    public static void main(String[] args) {

        int a[][] = {
            {1, 2, 3},
            {4, 5, 6}
        };

        for (int i = 0; i < a.length; i++) {

            for (int j = 0; j < a[i].length; j++) {

                System.out.print(a[i][j] + " ");

            }

            System.out.println();
        }
    }
}
*/

/*
class ArrayOperations {
    public static void main(String[] args) {

        int a[] = {10, 20, 30, 40};

        // Access
        int x = a[0];
        System.out.println("Access: " + x);

        // Update
        a[1] = 50;
        System.out.println("Updated: " + a[1]);

        // Find length
        System.out.println("Length: " + a.length);

        // Traverse
        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i]);
        }
    }
}
*/

/*
class ArraySearch {
    public static void main(String[] args) {

        int a[] = {10, 20, 30, 40, 50};

        int search = 30;
        boolean found = false;

        for (int i = 0; i < a.length; i++) {

            if (a[i] == search) {
                System.out.println("Element found at index: " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Element not found");
        }
    }
}
*/

/*
import java.util.Arrays;

class ArraySort {
    public static void main(String[] args) {

        int a[] = {40, 10, 30, 20};

        Arrays.sort(a);

        System.out.println(Arrays.toString(a));
    }
}
*/

/*
class VarargsExample {

    static void add(int... numbers) {

        int sum = 0;

        for (int n : numbers) {

            sum = sum + n;

        }

        System.out.println("Sum = " + sum);
    }

    public static void main(String[] args) {

        add(10, 20);

        add(5, 10, 15);
    }
}
*/