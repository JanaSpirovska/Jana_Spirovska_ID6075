public class Main {
    public static void main(String[] args) {

       Student student1 = new Student("Jana Spirovska", 6075, "Comp Sci");
       Student student2 = new Student("Jane Doe", 6321, "Business");
       Staff staff1 = new Staff("Robert Smith", 3421, "IT");
       Staff staff2 = new Staff("John Smith", 3422, "IT");

        Person[] personArray = {student1,student2, staff1, staff2};

        System.out.println("All people: ");
        for(Person person : personArray){
            person.displayDetails();
            System.out.println();
        }
    }
}