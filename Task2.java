
class Person {
    void showPerson() {
        System.out.println("This is a person.");
    }
}


class Doctor extends Person {
    void showDoctor() {
        System.out.println("I am a Doctor.");
    }
}


class Teacher extends Person {
    void showTeacher() {
        System.out.println("I am a Teacher.");
    }
}

class Engineer extends Person {
    void showEngineer() {
        System.out.println("I am an Engineer.");
    }
}


public class Main {
    public static void main(String[] args) {

        Doctor d = new Doctor();
        Teacher t = new Teacher();
        Engineer e = new Engineer();

        d.showPerson();
        d.showDoctor();

        System.out.println();

        t.showPerson();
        t.showTeacher();

        System.out.println();

        e.showPerson();
        e.showEngineer();
    }
}
