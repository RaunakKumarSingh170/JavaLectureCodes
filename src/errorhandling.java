public class errorhandling {
    static void main(String[] args) {
        System.out.println("Hello");
        try{
//            int a=5;
//            int b=0;
//            int c=a/b;
//            int arr[]={1,2,3};
            String str=null;

            System.out.println(str);

        }
        catch (Exception e){
            System.out.println(e);
            System.out.println("byee");
        }finally{
            System.out.println("hamesha chalenge ham");
        }
    }
}
