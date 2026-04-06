import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Person> contacts = new ArrayList<>();

        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();

            if (line.isEmpty()) {
                continue;
            }

            if (line.equalsIgnoreCase("print")) {
                printContacts(contacts);
            } else if (line.equalsIgnoreCase("sort name")) {
                contacts.sort(null);
            } else if (line.equalsIgnoreCase("sort dept")) {
                contacts.sort(
                        Comparator.comparing(Person::getDept, String.CASE_INSENSITIVE_ORDER)
                                .thenComparing(Person::getName, String.CASE_INSENSITIVE_ORDER)
                );
            } else {
                Person p = parsePerson(line);
                if (p != null) {
                    contacts.add(p);
                }
            }
        }
    }

    private static Person parsePerson(String line) {
        String[] parts = line.split(",", -1);

        String type = parts.length > 0 ? parts[0].trim() : "";
        String dept = parts.length > 1 ? parts[1].trim() : "";
        String name = parts.length > 2 ? parts[2].trim() : "";
        String id = parts.length > 3 ? parts[3].trim() : "";
        String email = parts.length > 4 ? parts[4].trim() : "";

        if (type.equalsIgnoreCase("Under")) {
            return new Under(dept, name, id, email);
        }
        if (type.equalsIgnoreCase("Grad")) {
            return new Grad(dept, name, id, email);
        }
        if (type.equalsIgnoreCase("Faculty")) {
            return new Faculty(dept, name, id, email);
        }
        if (type.equalsIgnoreCase("Staff")) {
            return new Staff(dept, name, id, email);
        }

        return null;
    }

    private static void printContacts(ArrayList<Person> contacts) {
        int under = 0;
        int grad = 0;
        int faculty = 0;
        int staff = 0;

        for (Person p : contacts) {
            if (p instanceof Under) {
                under++;
                System.out.println(p.writeOutput(under));
            }
            else if (p instanceof Grad) {
                grad++;
                System.out.println(p.writeOutput(grad));
            }
            else if (p instanceof Faculty) {
                faculty++;
                System.out.println(p.writeOutput(faculty));
            }
            else if (p instanceof Staff) {
                staff++;
                System.out.println(p.writeOutput(staff));
            }
        }
    }
}