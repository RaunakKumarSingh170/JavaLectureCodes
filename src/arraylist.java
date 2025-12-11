import java.util.ArrayList;
import java.util.LinkedList;

//import java.util.*; this line should be used as it contains almost all packages.
class arraylist{
    static void main(String[] args) {
       ArrayList<Integer> list=new ArrayList<>();
       list.add(5);
       list.add(10);
       list.add(1,30);
        System.out.println(list);
        for(int i=0; i< list.size();i++){
            System.out.println(list.get(i));
        }
        for(int num : list){
            System.out.println(num);
        }
        LinkedList<Integer> linkedList=new LinkedList<>();
    }
}