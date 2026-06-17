import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class App {
    public static void main(String[] args) throws Exception {
          List<Color> colors = new LinkedList<Color>(
            List.of(
                new Color("Giallo"),
                new Color("Blu"),
                new Color("Giallo"),
                new Color("Verde"),
                new Color("Nero"),
                new Color("Bianco")
            )
        );
        System.out.println("La lista dei colori:");
        for (Color color : colors){
            System.out.println(color.getName());
        }

        Set<Color> setColor = new HashSet<>(colors);

        List<Color> colors2 = new LinkedList<>(setColor);
        System.out.println("La lista dei colori senza duplicati:");
        for (Color color : colors2){
            System.out.println(color.getName());
        }


    }
}
