class StudentRecord {

    int id;
    String name;
    int marks;

    public static void main(String[] args) {

        Student s = new Student();

        s.id = 201;
        s.name = "Poo";
        s.marks = 82;

        System.out.println("ID: " + s.id);
        System.out.println("Name: " + s.name);
        System.out.println("Marks: " + s.marks);

        if (s.marks >= 75) {
            System.out.println("Grade: A");
        } else if (s.marks >= 60) {
            System.out.println("Grade: B");
        } else if (s.marks >= 40) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: Fail");
        }
    }
}
