public class Main2 {
    static void check( String user ,int sal){
            if (sal >50000){
                System.out.println(user + " eligible for loan");
            }
            else {
                System.out.println(user + " not aligible ");
            }
        }
    public static void main(String[] args ){

        Main2 obj = new Main2() ;

        int vsal = 60000;
        String vname = "Vibhor" ;
        check(vname , vsal);

        int rsal = 40000;
        String rname = "Ridhima" ;
        check(rname , rsal);

        check("Nileh" , 56000);
        
    }
}