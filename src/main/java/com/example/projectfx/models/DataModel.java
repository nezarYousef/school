package com.example.projectfx.models;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.Scanner;
public class DataModel {
    private static ArrayList<Course> courses = null;
    private static ArrayList<Student> students = null;
    private static ArrayList<Account>accounts=null;
    private static ArrayList<String > attendance =null;
    private static  ArrayList<Lecture>lectures=null;
    private static  ArrayList<Manager>manager =null;
    private String fileName;
    public DataModel() {
        initialize();
    }
    public static void initialize() {
        initializeCourses();
        initializeLectures();
        initializeStudents();
        initializeAccounts();
        initializeManager();
    }
    private static void initializeStudents() {
        if (students == null) {
            File file = new File("files/students.csv");
            if (file.exists()) {
                try (Scanner scanner = new Scanner(file)) {
                    // Read header line
                    scanner.nextLine();
                    students = new ArrayList<>();
                    while (scanner.hasNext()) {
                        String line = scanner.nextLine();
                        String[] data = line.split(", ");
                        ArrayList<Course> studentCourses = new ArrayList<>(); // Create a new ArrayList for each student
                        for (int i =6;i<data.length;i+=3) {
                            Course course = getCourseById(data[i]);
                            studentCourses.add(course);
                        }

                        students.add(new Student(data[0], data[1], data[2], data[3], data[4], studentCourses));
                    }
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                }
            } else {
                students = new ArrayList<>();
                students.add(new Student("M","Omar Al-sultan", "121212","0599111111","Gaza",courses));
                students.add(new Student("M","Nizar Al-qrem", "131313","0599222222","Gaza",courses));
                students.add(new Student("M","Ahmed Al-Shurafa", "141414","0599333333","Gaza",courses));
                students.add(new Student("M","Emad Al-Batsh", "151515","0599444444","Gaza",courses));
                students.add(new Student("M","Hassan Hamouda", "161616","0599555555","Gaza",courses));
                students.add(new Student("M","Moaz Al-Khazendar", "171717","0599666666","Gaza",courses));
                students.add(new Student("M","Abdullah Abu Zaid", "181818","0599777777","Gaza",courses));
                students.add(new Student("M","Amir Ayad", "191919","0599888888","Gaza",courses));
                students.add(new Student("M","Mohammed Jamal", "120201","0599999999","Gaza",courses));
                students.add(new Student("M","Bilal Abu Al-Khair", "130301","0599911111","Gaza",courses));
            }
        }
    }
    public void saveStudents() {
        try (PrintWriter pw = new PrintWriter("files/students.csv")) {
            pw.println("gender, studentName, univID, phoneNum, address, accountCourses");
            for (Student s : students) {
                pw.println(s);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
    public void addStudent(Student student) {
        students.add(student);
    }
    public Student getStudentById(String id) {
        for (Student student : students) {
            if (Objects.equals(student.getUnivID(), id)) {
                return student;
            }
        }
        return null;
    }
    public ArrayList<Student> getStudents() {
        return students;
    }
    public Student deleteStudentById(String id) {
        for (Student student : students) {
            if (Objects.equals(student.getUnivID(), id)) {
                students.remove(student);
                return student;
            }
        }
        return null;
    }
    public Course deleteStudentCourseById(String courseId,String studentId) {
        ArrayList<Course>courseArrayList =(getStudentById(studentId).getStudentCourses1());
        for (Course course :courseArrayList) {
            if (Objects.equals(course.getCourseId(),courseId)) {
                courseArrayList.remove(course);
                return course;
            }
        }
        return null;
    }
    private static void initializeCourses() {
        if (courses == null) {
            File file = new File("files/course.csv");
            if (file.exists()) {
                try (Scanner scanner = new Scanner(file)) {
                    //read header line
                    scanner.nextLine();
                    courses = new ArrayList<>();
                    while (scanner.hasNext()) {
                        String s = scanner.nextLine();
                        String[] strings = s.split(", ");
                        courses.add(new Course(strings[0],strings[1],strings[2]));
                    }

                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                }
            } else {
                courses = new ArrayList<>();
                courses.add(new Course("java","E2020","Programming Book"));
                courses.add(new Course("Logic Design","L3030","Design Book"));
                courses.add(new Course("Physics","k4040","Physics Book"));
                courses.add(new Course("Calculus","C5050","Calculus Book"));
                courses.add(new Course("Electrical Circuits","D6060","Electrical Circuits Book"));

            }
        }
    }
    public void saveCourses() {
        try (PrintWriter pw = new PrintWriter("files/course.csv")) {
            pw.println("Course Name, Course ID, Book Name");
            for (Course c : courses) {
                pw.println(c);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
    public void addCourse(Course course){
        courses.add(course);
    }
    public ArrayList<Course> getCourses(){
        return courses;
    }
    public static Course getCourseById(String id) {
        for (Course course : courses) {
            if (Objects.equals(course.getCourseId(), id)) {
                return course;
            }
        }
        return null;
    }
    public Course deleteCourseById(String id) {
        for (Course course : courses) {
            if (Objects.equals(course.getCourseId(), id)) {
                courses.remove(course);
                return course;
            }
        }
        return null;
    }
    public void deleteDeletedCourseById(String courseId) {
        for (Student student :students) {
            ArrayList<Course> courseArrayList = (getStudentById(student.getUnivID()).getStudentCourses1());
            for (Course course : courseArrayList) {
                if (Objects.equals(course.getCourseId(), courseId)) {
                    courseArrayList.remove(course);
                }
            }
        }
    }
    private static void initializeAccounts() {
        if (accounts == null) {
            File file = new File("files/accounts.csv");
            if (file.exists()) {
                try (Scanner scanner = new Scanner(file)) {
                    //read header line
                    scanner.nextLine();
                    accounts = new ArrayList<>();
                    while (scanner.hasNext()) {
                        String s = scanner.nextLine();
                        String[] strings = s.split(", ");
                        ArrayList<Course> accountCourse = new ArrayList<>();
                        for (int i =3;i<strings.length;i+=3) {
                            Course course = getCourseById(strings[i]);
                            accountCourse.add(course);
                        }
                        accounts.add(new Account(new Lecturer(strings[0],accountCourse),strings[1],accountCourse));

                    }
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                }
            } else {
                ArrayList<Course>courseForAccount= new ArrayList<>();
                courseForAccount.add(courses.get(0));
                courseForAccount.add(courses.get(1));
                accounts = new ArrayList<>();
                // add Test data when you run the program for the first time
                accounts.add(new Account(new Lecturer("L1",courseForAccount),"0000",courseForAccount));
                accounts.add(new Account(new Lecturer("L2",courseForAccount),"1111",courseForAccount));
            }
        }
    }
    public void saveAccounts() {
        try (PrintWriter pw = new PrintWriter("files/accounts.csv")) {
            //print header line
            pw.println("lecturer Name, password, Courses");
            for (Account a : accounts) {
                //print each account object as string
                pw.println(a);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
    public ArrayList<Account> getAccounts() {
        return accounts;
    }
    public boolean isAccessibleLecturer(String name,String password) {
        for (Account account : accounts) {
            if ((Objects.equals(account.getLecturerName(),name) && (Objects.equals(account.getPassword(),password)))){
                return true;
            }
        }
        return false;
    }
    public void addAccount(Account account){
        accounts.add(account);
    }
    private static void initializeManager() {
        if (manager == null) {
            File file = new File("files/manager.csv");
            if (file.exists()) {
                try (Scanner scanner = new Scanner(file)) {
                    //read header line
                    scanner.nextLine();
                    manager = new ArrayList<>();
                    while (scanner.hasNext()) {
                        String s = scanner.nextLine();
                        String[] strings = s.split(", ");
                        manager.add(new Manager(strings[0],strings[1]));
                    }

                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                }
            } else {
                manager = new ArrayList<>();
                manager.add(new Manager("manager","4321"));
            }
        }
    }
    public void saveManager() {
        try (PrintWriter pw = new PrintWriter("files/manager.csv")) {
            pw.println("Manager Name, Password");
            for (Manager c : manager) {
                pw.println(c);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
    public ArrayList<Manager> getManager() {
        return manager;
    }

    public boolean isAccessibleManager(String name,String password) {
        for (Manager manager1 : manager) {
            if ((Objects.equals(manager1.getName(),name) && (Objects.equals(manager1.getPassword(),password)))){
                return true;
            }
        }
        return false;
    }
    public Account removeAccountByName(String name) {
        for (Account account : accounts) {
            if (Objects.equals(account.getLecturerName(), name)) {
                accounts.remove(account);
                return account;
            }
        }
        return null;
    }
    public Account getAccountByName(String name) {
        for (Account account : accounts) {
            if (Objects.equals(account.getLecturerName(), name)) {
                return account;
            }
        }
        return null;
    }
    private static void initializeLectures() {
        if (lectures == null) {
            File file = new File("files/lectures.csv");
            if (file.exists()) {
                try (Scanner scanner = new Scanner(file)) {
                    scanner.nextLine();
                    lectures = new ArrayList<>();
                    while (scanner.hasNext()) {
                        String line = scanner.nextLine();
                        String[] data = line.split(", ");
                        lectures.add(new Lecture(data[0], data[1],getCourseById(data[2])));
                    }
                    addListOfLecturesToCourse();
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                }
            } else {
                lectures = new ArrayList<>();
                lectures.add(new Lecture("Object-Oriented Programming","k100",getCourseById("E2020")));
                lectures.add(new Lecture("Strings","k100",getCourseById("E2020")));
                lectures.add(new Lecture("Flip-Flops","k200",getCourseById("L3030")));
                lectures.add(new Lecture("Counters","k200",getCourseById("L3030")));
                lectures.add(new Lecture("Electricity","k300",getCourseById("k4040")));
                lectures.add(new Lecture("Waves","k300",getCourseById("k4040")));
                lectures.add(new Lecture("Algebra","k400",getCourseById("C5050")));
                lectures.add(new Lecture("Complex Numbers","k400",getCourseById("C5050")));
                lectures.add(new Lecture("Kirchhoff's Laws","k400",getCourseById("D6060")));
                lectures.add(new Lecture("Ohm's Law","k400",getCourseById("D6060")));


                addListOfLecturesToCourse();

            }

        }
    }
    public void saveLectures() {
        try (PrintWriter pw = new PrintWriter("files/lectures.csv")) {
            pw.println("Lecture Name, class Room, Course ID, Course Name");
            for (Lecture lecture : lectures) {
                pw.println(lecture);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
    public void addLecture(Lecture lecture){
        lectures.add(lecture);
    }
    public Lecture getLectureByName(String lectureName) {
        for (Lecture lecture :lectures) {
            if (Objects.equals(lecture.getLectureName(),lectureName)) {
                return lecture;
            }
        }
        return null;
    }
    public Lecture deleteLectureByName(String lectureName) {
        for (Lecture lecture :lectures) {
            if (Objects.equals(lecture.getLectureName(),lectureName)) {
                lectures.remove(lecture);
                return lecture;
            }
        }
        return null;
    }
    public static void addListOfLecturesToCourse(){
        for (Course course :courses){
            ArrayList<Lecture>lectures1=new ArrayList<>();
            for (Lecture lecture:lectures){
                if (Objects.equals(course.getCourseId(),(lecture.getCourse().getCourseId()))){
                    lectures1.add(lecture);
                }
            }if (!lectures1.isEmpty()) {
                course.setLectures(lectures1);
            }

        }
    }
    public Lecture getLectureFromCourseByName(Course course,String lectureName){
        ArrayList<Lecture>lecturesOfCourse = course.getLectures();
        for (Lecture l:lecturesOfCourse){
            if (Objects.equals(l.getLectureName(),lectureName)){
                return l;
            }
        }
        return null;
    }
    public void initializeAttendanceFile(String lectureName){
        fileName= "files/" +getLectureByName(lectureName).getCourse().getCourseName()+".csv";
        File file =new File(fileName);
        if(file.exists()) {
            if (attendance == null) {
                ReadingAttendFile(file);
            }
        }
        else {
            attendance = new ArrayList<>();

        }
    }
    public void initializeAttendanceFileForTableView(String lectureName){
        fileName= "files/" +getLectureByName(lectureName).getCourse().getCourseName()+".csv";
        File file =new File(fileName);
        if(file.exists()) {
            if (attendance == null) {
                ReadingAttendFile(file);
            }
        }
        else {
            attendance = new ArrayList<>();

        }
    }
    public void initializeAttendanceFileForReading (String courseID){
        fileName= "files/" +getCourseById(courseID).getCourseName()+".csv";
        File file =new File(fileName);
        if(file.exists()) {
            if (attendance == null|| attendance !=null) {
                ReadingAttendFile(file);
            }
        }
    }
    private void ReadingAttendFile(File file) {
        try (Scanner scanner = new Scanner(file)) {
            // Read header line
            scanner.nextLine();
            attendance = new ArrayList<>();
            while (scanner.hasNext()) {
                String line = scanner.nextLine();
                attendance.add(line);
                String[] data = line.split(", ");
                String sName =data[0];
                String sId =data[1];
                String lectureNam =data[2];
                String classRoom =data[3];
                String courseId = data[4];
                String courseName =data[5];
                String isPresent = data[6];
                Course course =getCourseStudentById(getStudentById(sId),courseId);
                ///////////////////////////////////////
                if (course==null) {
                    continue;
                }
                getLectureFromCourseByName(course, lectureNam).setPresent(Integer.parseInt(isPresent));
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
    public void addAttendance(String lectureName,String studentId){
        Student s = getStudentById(studentId);
        Course c =getCourseStudentById(s,getLectureByName(lectureName).getCourse().getCourseId());
        Lecture l= getLectureFromCourseByName(c,lectureName);
        l.setPresent(1);
        attendance.add(s.getName()+", "+s.getUnivID()+", "+l.getLectureName()+", "+l.getClassRoom()+", "+
                c.getCourseId()+", "+c.getCourseName()+", "+l.getPresent());
    }
    public void saveAttendance(String lectureName) {
        fileName= "files/" + getLectureByName(lectureName).getCourse().getCourseName()+".csv";
        for (Student student:students){
            Course c =getCourseStudentById(student,getLectureByName(lectureName).getCourse().getCourseId());

            if (c.getLectures().contains(getLectureByName(lectureName))&&(!isRegisteredInAttendance(student.getUnivID(),lectureName))){
                Lecture l= getLectureFromCourseByName(c,lectureName);
                l.setPresent(0);
                attendance.add(student.getName()+", "+student.getUnivID()+", "+lectureName+", "+l.getClassRoom()+", "+
                        c.getCourseId()+", "+c.getCourseName()+", "+l.getPresent());

            }
        }
        try (PrintWriter pw = new PrintWriter(fileName)) {
            pw.println("Student Name, Student ID, Lecture Name, class Room, Course ID, Course Name, is Present");
            for (String string : attendance) {
                pw.println(string);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
    public boolean isRegisteredInAttendance(String studentID, String lectureName) {
        for (String s : attendance){
            if (s.contains(studentID)&&s.contains(lectureName))
                return true;
        }
        return false;
    }
    public void editPresent(String studentID, String lectureName, String newPresentValue) {
        Iterator<String> iterator = attendance.iterator();
        while (iterator.hasNext()) {
            String s = iterator.next();
            if (s.contains(studentID) && s.contains(lectureName)) {
                iterator.remove(); // Remove the element using the iterator
                Student student = getStudentById(studentID);
                Course course = getCourseStudentById(student, getLectureByName(lectureName).getCourse().getCourseId());
                Lecture lecture = getLectureFromCourseByName(course, lectureName);
                lecture.setPresent(Integer.parseInt(newPresentValue));
                attendance.add(student.getName() + ", " + student.getUnivID() + ", " + lectureName + ", " + lecture.getClassRoom()
                        + ", " + course.getCourseId() + ", " + course.getCourseName() + ", " + lecture.getPresent());
                break;
            }
        }
    }
    public  Course getCourseStudentById(Student student,String id) {
        ArrayList<Course>courseArrayList =student.getStudentCourses1();
        for (Course course : courseArrayList) {
            if (course.getCourseId().equals(id)) {
                return course;
            }
        }
        return null;
    }
    public ArrayList<String>getAttendanceArray(){
        return attendance;
    }
    public ArrayList<Student> getNonCommittedStudent(Course course) {
        initializeAttendanceFileForReading(course.getCourseId());

        ArrayList<Student> nonCommittedStudents = new ArrayList<>();
        ArrayList<String> courseLectures = new ArrayList<>();
        for (String lecture : attendance) {
            if (lecture.contains(course.getCourseId())) {
                courseLectures.add(lecture);
            }
        }
        for (Student student : students) {
            double sum = 0;
            if (getCourseStudentById(student, course.getCourseId()) != null) {
                for (String lecture : courseLectures) {
                    if (lecture.contains(student.getUnivID())) {
                        String[] lectureData = lecture.split(", ");
                        sum += Double.parseDouble(lectureData[6]);
                    }
                }
                double attendancePercentage = (sum / course.getLectures().size()) * 100.0;
                student.setAttendancePercentage(attendancePercentage);
                if (attendancePercentage <= 25) {
                    nonCommittedStudents.add(student);
                }
            }
        }
        return nonCommittedStudents;
    }
}