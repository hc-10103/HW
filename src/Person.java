public abstract class Person implements Comparable<Person> {
    protected String dept;
    protected String name;
    protected String id;
    protected String email;

    public Person(String dept, String name, String id, String email) {
        this.dept = normalize(dept);
        this.name = normalize(name);
        this.id = normalize(id);
        this.email = normalize(email);
    }

    private String normalize(String value) {
        if (value == null || value.trim().isEmpty()) {
            return "Not Yet Defined";
        }
        return value.trim();
    }

    public String getDept() {
        return dept;
    }

    public String getName() {
        return name;
    }

    public int compareTo(Person other) {
        int result = this.name.compareToIgnoreCase(other.name);
        if (result != 0) {
            return result;
        }
        return this.dept.compareToIgnoreCase(other.dept);
    }

    public abstract String writeOutput(int number);
}