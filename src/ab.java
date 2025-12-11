abstract class Animaliaa{
    abstract void Eat();
}
class kutta extends Animaliaa{
    void Eat(){
        System.out.println("om patel........");
    }
}
class ab{
    public static void main(String[] args) {
        Animaliaa obj = new kutta();
        obj.Eat();
    }
}