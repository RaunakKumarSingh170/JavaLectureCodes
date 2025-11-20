interface A3{
    void sleep();
    default void data (){
        System.out.println("hhahaha");
    }
}
interface B3{
    void sleep();
}
class C implements A3,B3{
    public void sleep(){
        System.out.println("lololollooll");
    }
}
class createMultipleInheritance{
    static void main(String[] args) {
    C obj = new C();
    obj.sleep();
    obj.data();
    }
}