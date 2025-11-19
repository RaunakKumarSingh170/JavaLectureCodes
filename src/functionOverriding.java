class Animalia{
    void eat(){
        System.out.println("pizza");
    }
}
class Dogia extends Animalia{
    void eat(){
        System.out.println("biryani");
    }
    void data(){
        System.out.println("hello");
    }
}
class functionOverriding{
  public static void main(String[] args) {
        //Dog s1=new Dog();
        //s1.eat();
        Animalia s1=new Dogia();
        s1.eat();
    }
}