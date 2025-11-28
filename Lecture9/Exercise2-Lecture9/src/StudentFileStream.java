import java.io.*;

public class StudentFileStream {
    public void printData(Student student) {
        System.out.println("Student name: " + student.name);
        System.out.println("Student index: " + student.indexNum);
        System.out.println("Student record number: " + student.recordNum);
        System.out.println("Student phone number: " + student.phoneNum);
    }

    public void writeToFile(Student student, String fileName) { //We need the object and where the file is saved
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileName);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(student);
            System.out.println("Student is serialised, before deserialisation: ");
            printData(student);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Student readFromFile(String fileName) { //The return type of the method is the object itself, Student student
       Student result = new Student();
        try {
           FileInputStream fileInputStream = new FileInputStream(fileName);
           ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
           result =  (Student) objectInputStream.readObject(); //We cast it
           System.out.println("After deserialisation: ");
           printData(result);

       } catch (IOException | ClassNotFoundException e) {
           e.printStackTrace();
       }
       return result;
    }


}
