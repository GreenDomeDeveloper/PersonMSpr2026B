public class PersonTest {
    public static void main(String[] args) {
        Person one = new Person();
        Person two = new Person("Tom Jones",23);

        System.out.println(one);
        System.out.println(two);

        one.setName("Sue Cook");
        one.setAge(-65);

        System.out.println(one);

        two.hasBirthday();

        System.out.println(two);
    }
}
