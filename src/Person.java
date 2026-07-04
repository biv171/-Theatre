public class Person {
    public String name;
    public String surname;
    public Integer age;
    public Integer height;
    public Gender gender;

    public Person (String surname, String name, Integer height) {
        this.surname = surname;
        this.name = name;
        this.height = height;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void writeNameSurname () {
        System.out.println(surname + name);
    }
}
