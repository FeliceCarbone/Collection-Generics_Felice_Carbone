import java.util.Set;
import java.util.Arrays;
import java.util.HashSet;

public class App {
    public static void main(String[] args) throws Exception {
        int [] numbers = {14, 56, 22, 33, 14};

        System.out.println("Lista dei numeri: " + Arrays.toString(numbers));
        
        Set<Integer> setNumber = new HashSet<>();

        for (int number : numbers) {
            setNumber.add(number); 
        }

        System.out.println("Lista senza duplicati: " + setNumber);
    
    }
}
