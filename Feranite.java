import java.util.Scanner;
public class Feranite {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        // int fera = sc.nextInt();

        // //  F = (C*9/5)-32
        // //  C = (F-32)*5/9

        // float cels = (fera-32)*5/9.0f;
        // System.out.println("temperature in celsiuce: "+cels);

        int inch = sc.nextInt();
        float meter = inch*0.0254f;
        System.out.println(meter);
    }
}
