abstract class Person {
    private String name;
    private int age;

    protected Person(String name, int age) throws InvalidAgeException {
        this.name = name;
        if(age < 18){
            throw new InvalidAgeException("Age must be 18 or above");
        }
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
    public abstract String getDetails();
}

