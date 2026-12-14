package Custom.Entity;

public class User {

    private String id;
    private int age;
    private String name;
    private String number;
    public User() {
    }

    public User(String id, int age, String name, String number) {
        this.id = id;
        this.age = age;
        this.name = name;
        this.number = number;
    }

    public String getId() {
        return id;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public String getNumber() {
        return number;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNumber(String number) {
        this.number = number;
    }
}
