public class Lec2code2 {
    static void main(String[]args){
    String a ="Raunak";
    String b="";
       for(int i =a.length()-1;i>=0;i--){
        b+=a.charAt(i);
     }
      if (a.equals(b)){
        System.out.println("Palindrome");
     }
      else{
        System.out.println("not Palindrome");
     }

    }}