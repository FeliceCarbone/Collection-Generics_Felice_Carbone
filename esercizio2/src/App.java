import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        List<Person> people = new LinkedList<Person>(
            List.of(
                new Person("Luca", "Viola"),
                new Person("Antonio","Bianchi"),
                new Person("Paolo", "Verdi"),
                new Person("Mario", "Neri"),
                new Person("Marco", "Gialli")
            )
        );
        Scanner scanner = new Scanner(System.in);
        System.out.println("Scegli la persona che vuoi modificare:");

        for (int i = 0; i < people.size(); i++) {
            Person person = people.get(i);
            System.out.println(i + " - " + person.getName() + " " + person.getSurname());
        }

        System.out.print("Inserisci il numero dell'indice: ");
        int modifica = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Modifica il nome: ");
        String nuovoNome = scanner.nextLine();
        
        System.out.print("Modifica il cognome: ");
        String nuovoCognome = scanner.nextLine();

        Person modificaPersona = people.get(modifica);
        modificaPersona.setName(nuovoNome);
        modificaPersona.setSurname(nuovoCognome);

        System.out.println("Nuova lista");
        for (Person person : people){
            System.out.println(person.getName() + " " + person.getSurname());
        }
    }

    
}
