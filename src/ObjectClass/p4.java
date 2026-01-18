package ObjectClass;

public class p4 {
    public static void main(String[] args) {

        String s1 = "shivin gaukhar";

        System.out.println(s1.length());
        System.out.println(s1.toUpperCase());
        System.out.println(s1.toLowerCase());
        System.out.println(s1.charAt(2));
        System.out.println(s1.concat(" singh"));
        System.out.println(s1.contains("gau"));
        System.out.println(s1.startsWith("shi"));
        System.out.println(s1.endsWith("har"));
        System.out.println(s1.indexOf('g'));
        System.out.println(s1.lastIndexOf('a'));
        System.out.println(s1.replace('a', 'A'));
        System.out.println(s1.substring(7));
        System.out.println(s1.substring(0, 6));
        System.out.println(s1.split("ansh"));

        String s2 = "  hello java  ";
        System.out.println(s2.trim());

        System.out.println(s1.equals("shivin gaukhar"));
    }
}
