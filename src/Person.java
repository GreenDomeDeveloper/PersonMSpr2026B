public class Person {
    private String name;
    private int age;


    @Override
    public String toString() {
        return name+" is "+age+" years old.";
    }

    public Person() {
        name = "John Doe";
        age = 42;
    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (isValidAge(age)){
            this.age = age;
        } 
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void hasBirthday(){
        age++;
    }

    //Add private helper

    private boolean isValidAge(int age){
        if (age >= 0){
            return true;
        } else {
            return false;
        }
    }
}
