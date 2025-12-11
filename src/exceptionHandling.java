public class exceptionHandling {
    public static void main(String[] args) {

        try {
            voteage(15);
        } catch (Exception e) {
            System.out.println(e);
            // TODO: handle exception
        }
    }
    static void voteage(int age){
        System.out.println("check vote ");
        if(age<18){
            throw new IllegalArgumentException("aap vote nahi de sakte ho");
        }

    }

}