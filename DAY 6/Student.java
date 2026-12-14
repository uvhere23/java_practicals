class Student { static String institute = "The tech forge academy";
int RollNo;

Student(int RollNo) {
    this.RollNo = RollNo;

    static void showInstitute() {
        System.out.println(institute);
    }
}
Student.showInstitute();
Student a = new Student(101);
Student b = new Student(102);
}
