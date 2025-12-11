import java.util.*;

class student2 {
    String name;
    int Rollno;
    public student2(int Rollno,String name){
        this.name=name;
        this.Rollno=Rollno;
    }
}
class NameSorted implements Comparator<student2>{
    public int compare(student2 s1,student2 s2){
        return s1.name.compareTo(s2.name);
    }
}
class NAMESORTED{
    static void main(String[] args) {
        ArrayList<student2> list=new ArrayList<>();
        list.add(new student2(1,"Raunak"));
        list.add(new student2(2,"omPatel"));
        Collections.sort(list,new NameSorted());
        for(student2 s1: list){
            System.out.println(s1.Rollno+ " "+s1.name);
        }
    }
}