package Custom.Entity;

public class User {

    private String id;
    private int age;
    private String name;
    private String number;
    private String email;
    private String password;
    public User() {
    }

    public User(String id,int age, String name, String number, String email, String password) {
        this.id = id;
        this.age = age;
        this.name = name;
        this.number = number;
        this.email = email;
        this.password = password;
    }
    public User(int age, String name, String number, String email, String password) {
        this.age = age;
        this.name = name;
        this.number = number;
        this.email = email;
        this.password = password;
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
    public String getEmail(){
        return email;
    }
    public String getPassword(){
        return password;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
