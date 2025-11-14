public class polymorphism {
    void sum(){
        System.out.println("hello");
    }
    void sum(int a){
        System.out.println(a);
    }
    void sum(int a,int b){
        System.out.println(a+b);
    }

    static void main(String[] args) {
        polymorphism obj=new polymorphism();
        obj.sum(7);
    }
}
