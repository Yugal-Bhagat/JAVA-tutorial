public class condition {
    public static void main(String[] args) {
        boolean a= true;
        boolean b= false;
// this condition for logical And ( && )
        if (a && b){
            System.out.println("yes");
        }
        else{
            System.out.println("no");
        }

        //this condition for logical Or (||)
        if (a || b){
            System.out.println("yes");
        }
        else{
            System.out.println("no");
        }


        //this condition for logical not (!)
        System.out.println("the not of [a]:" + !a);
        System.out.println("the not of [b]:" + !b);
        
        if (!b){
            System.out.println("yes");
        }
        else{
            System.out.println("no");
        }

    }
}
