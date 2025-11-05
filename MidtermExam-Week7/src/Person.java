public class Person {
    protected String name;
    protected int universityId;

    public Person(String name, int universityId) {
        this.name = name;
        this.universityId = universityId;
    }

    public String getName() {
        return name;
    }

    public int getUniversityId() {
        return universityId;
    }

    public void displayDetails() {
            System.out.print("Name: " + name);
            System.out.println();
            System.out.print("University ID: " + universityId);
            System.out.println();

    }
}
