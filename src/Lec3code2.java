public class Lec3code2 {
    static void main(String[] args){
        String str="hello is powerful";
        String a[]=str.split(" ");
        String largest="";
        for(String val: a){
            if(val.length()>largest.length()){
                largest=val;
            }
        }
        System.out.println("Largest word: "+largest);
    }
}
