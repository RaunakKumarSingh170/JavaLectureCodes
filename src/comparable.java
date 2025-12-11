import java.util.ArrayList;
import java.util.*;

class Student1 implements Comparable<Student1>{
    String name;
    int RollN;

    public Student1(int RollN,String name){
        this.name=name;
        this.RollN=RollN;
    }
    public int compareTo(Student1 s1){
        return this.RollN-s1.RollN;
    }
    public String toString(){
        return RollN + " " + name;
    }
}
class comparable{
    static void main(String[] args) {
        ArrayList<Student1> list=new ArrayList<>();
        list.add(new Student1(10,"om"));
        list.add(new Student1(1,"ankit"));
        Collections.sort(list);
        System.out.println(list.toString());
    }
}