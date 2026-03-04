public class stringMethod {
    public static void main(String[] args){
    String str = "Yugal bhagat";
    System.out.println(str);
    System.out.println(str.length());
    System.out.println(str.toUpperCase());
    System.out.println(str.toLowerCase());
    
    String str1 = "     yugal   bhagat       ";
    System.out.println(str1);
System.out.println(str1.trim());
System.out.println(str.substring(2,8));
System.out.println(str.replace('g', 'm'));
System.out.println(str.replace("gal", "yo"));
System.out.println(str.startsWith("Yu"));
System.out.println(str.endsWith("at"));
System.out.println(str.charAt(3));
System.out.println(str.indexOf("ag"));
// System.out.println(str.indexOf("galyu"));
// System.out.println(str.indexOf("ga",3));
// System.out.println(str.lastIndexOf("ga"));
// System.out.println(str.equals("Yugal bhagat"));
System.out.println(str.equalsIgnoreCase("yuGal bhAgaT"));
    }
}
