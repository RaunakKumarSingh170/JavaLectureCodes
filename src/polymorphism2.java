public class polymorphism2 {
    void area(int r){
        System.out.println("circumference of the circle :  "+2*3.14*r);
        System.out.println("Area of the circle : "+3.14*r*r);
    }
    void area(int a,int b){
        System.out.println("Area of the square : "+a*b);
    }

    static void main(String[] args) {
    polymorphism2 obj=new polymorphism2();
    obj.area(2);
    }}
