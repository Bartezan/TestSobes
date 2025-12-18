import java.util.Objects;

public class Student {
    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public boolean equals (Object o){
        if (this == o) return true;

        if (o==null||this.getClass() != o.getClass())return false;

        return this.age == ((Student) o).age && this.name.equals(((Student)o).name);
    }

    @Override
    public int hashCode(){
        return Objects.hash(this.name,this.age);    }
}
