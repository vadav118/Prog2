
import java.time.Year;

class Person{
    public String name;
    public String email;
    public int yearOfBith;

    public int howOldAreYou(){
        return Year.now().getValue()-yearOfBith;
    }
}


public class people {
    public static void main(String[] args) {
        Person p1 = new Person();
        p1.name ="Anna";
        p1.email="anna@gmail.com";
        p1.yearOfBith=1990;

        System.out.println(p1.howOldAreYou());
    }
}