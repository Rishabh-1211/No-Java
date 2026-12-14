/*
class StringExample {
    public static void main(String[] args) {

        String city = "Mumbai";
        String course = "Core Java";

        String name = new String("Riya");
    }
}
*/


class StringExample {
    public static void main(String[] args) {

        String name = "Java Programming";

        // 1. length()
        System.out.println("Length: " + name.length());

        // 2. charAt()
        System.out.println("Character at index 0: " + name.charAt(0));

        // 3. toUpperCase()
        System.out.println("Uppercase: " + name.toUpperCase());

        // 4. toLowerCase()
        System.out.println("Lowercase: " + name.toLowerCase());

        // 5. equals()
        String a = "Java";
        String b = "Java";
        System.out.println("Equals: " + a.equals(b));

        // 6. concat()
        System.out.println("Concat: " + a.concat(" Programming"));

        // 7. substring()
        System.out.println("Substring: " + name.substring(5));

        // 8. contains()
        System.out.println("Contains Java: " + name.contains("Java"));

        // 9. indexOf()
        System.out.println("Index of P: " + name.indexOf('P'));

        // 10. trim()
        String text = "   Hello Java   ";
        System.out.println("Trim: " + text.trim());

        // 11. replace()
        System.out.println("Replace: " + name.replace("Java", "Python"));

        // 12. startsWith()
        System.out.println("Starts with Java: " + name.startsWith("Java"));

        // 13. endsWith()
        System.out.println("Ends with Programming: " + name.endsWith("Programming"));
    }
}


/*
class StringExample {
    public static void main(String[] args) {

        String a = "Java";
        String b = new String("Java");

        System.out.println(a.equals(b));
    }
}
*/

/*
class StringTypes {
    public static void main(String[] args) {

        // String
        String s = "Hello";
        s = s.concat(" Java");
        System.out.println(s);

        // StringBuffer
        StringBuffer sb = new StringBuffer("Hello");
        sb.append(" Java");
        System.out.println(sb);

        // StringBuilder
        StringBuilder sbd = new StringBuilder("Hello");
        sbd.append(" Java");
        System.out.println(sbd);
    }
}
*/