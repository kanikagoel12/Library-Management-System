import java.util.Scanner;

public class Students {
    Scanner sc = new Scanner(System.in);
    Student theStudents[] = new Student[50];
    public static int totalStudents;

    public void addStudent(Student s){
        for(int i=0;i<totalStudents;i++){
            if(theStudents[i].regNum.equalsIgnoreCase(s.regNum)){
                System.out.println("Student is already registered.");
                return;
            }
        }
        if(totalStudents<50){
            theStudents[totalStudents++] = s;
        }
    }

    public void showAllStudents(){
        System.out.println("S.No\t\tReg.No\t\tName\n");
        for(int i=0;i<totalStudents;i++){
            System.out.println(i+1+"\t\t"+theStudents[i].regNum+"\t\t"+theStudents[i].studentName);
        }
    }

    public int isStudent(){
        System.out.println("Enter Registration Number of Student");
        String regNum = sc.nextLine();
        for(int i=0;i<totalStudents;i++){
            if(theStudents[i].regNum.equalsIgnoreCase(regNum)){
                return i;
            }
        }
        System.out.println("Student is not registered.");
        System.out.println("Get Registered First");
        return -1;
    }

    public void checkOutBook(books book){
        int studentIndex = this.isStudent();
        if(studentIndex != -1){
            System.out.println("Checking out...");
            book b = book.checkOutBook();
            if(b!=null){
                if(theStudents[studentIndex].booksCount<=3){
                    System.out.println("Adding book.");
                    theStudents[studentIndex].borrowedBooks[theStudents[studentIndex].booksCount] = b;
                    theStudents[studentIndex].booksCount++;
                    System.out.println("Checked out.");
                }
                else{
                    System.out.println("Maximum limit reached.");
                }
            }
            else{
                System.out.println("Book is not available.");
            }
            dispStatus(theStudents[studentIndex]);
        }

    }

    public void checkInBook(books book){
        int studentIndex = this.isStudent();
        if(studentIndex !=-1){
            System.out.println("Checking in...");
            Student s = theStudents[studentIndex];
            System.out.println("Enter Name of book to check in");
            String name = sc.nextLine();
            for(int i=0;i<s.booksCount;i++){
                if(name.equalsIgnoreCase(s.borrowedBooks[i].bookName)){
                    book.checkInBook(s.borrowedBooks[i]);
                    s.booksCount--;
                    System.out.println("Checked in.");
                    dispStatus(s);
                    return;
                }
            }
            System.out.println("Book not found.");
        }
    }

    public void dispStatus(Student s){
        System.out.println( "\t\t\t\tSTATUS\n");
        System.out.println("Name\t\t"+s.studentName+"\nReg.No\t\t"+s.regNum+"\nBooks Borrowed\t"+s.booksCount);
        for(int i=0;i<s.booksCount;i++){
            System.out.println(s.borrowedBooks[i].bookName);
        }

    }
}
