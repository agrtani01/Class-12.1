import java.util.*; 

public class A { 
    public static void main(String[] args) { 
        
        Scanner s = new Scanner(System.in); 
        System.out.println("Enter the size of the array"); 
        int n = s.nextInt();

        ArrayList<Integer> arr = new ArrayList<Integer>();

        for (int i = 0; i<n; i++){
            System.out.println("Enter the elements of the array"); 
            arr.add(s.nextInt());

        }

        ArrayList<Integer> reversedArr = new ArrayList<Integer>();

        for(int i = n - 1; i>= 0; i--){
            reversedArr.add(arr.get(i));
        }
        System.out.println("The reversed array is: " + reversedArr);
    } 
}