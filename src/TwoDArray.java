public class TwoDArray {
    int Sum(int arr[][]){
        int data=0;
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++){
                data+=arr[i][j];
            }
        }
    return data;}

    static void main(String[] args) {
        int arr[][]={{1,2},{3,4}};
TwoDArray s1=new TwoDArray();
int val= s1.Sum(arr);
System.out.println(val);}}