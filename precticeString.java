public class precticeString {
    public static void main(String[] args) {
        String str = "Yugal BhagAt !";
      str = str.toLowerCase();
      System.out.println(str);


      System.out.println(str.replace(" ", "_"));


      String str1 = "Dear <|name|>, Thanks a lot";
      str1 = str1.replace("<|name|>", "MEEHIR");
      System.out.println(str1);
    //   System.out.printf("Dear %s ,thanks a lot","MEEHIR");


    String str2 = "yuagl bhgat   meehir";
    System.out.println(str2.indexOf("  "));
    System.out.println(str2.indexOf("   "));

    
    System.out.println(" \"Dear Meehir,\n\t This Java cource is nice.\n\t Thanks\" ");
      
    }
}
