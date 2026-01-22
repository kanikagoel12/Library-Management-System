import java.awt.print.Book;
import java.util.Scanner;

public class Library {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("********************Welcome to the Kanika's Library!********************");
        System.out.println("Select From The Following Menu:");
        System.out.println(
                "**********************************************************************");
        books objBooks = new books();
        Students objStudent = new Students();

        int choice;

        do{
            objBooks.dispMenu();
            choice = sc.nextInt();

            switch (choice){
                case 0:
                    System.out.println("Exiting the program...");
                    break;
                case 1:
                    book b = new book();
                    objBooks.addBook(b);
                    break;
                case 2:
                    objBooks.updateBookQty();
                    break;
                case 3:
                    System.out.println("Press 1 to search by S.No.");
                    System.out.println("Press 2 to search by Author Name.");
                    System.out.println("Press 3 to search by Book Name.");
                    int searchChoice = sc.nextInt();
                    switch (searchChoice){
                        case 1:
                            objBooks.searchBySno();
                            break;
                        case 2:
                            objBooks.searchByAuthorName();
                            break;
                        case 3:
                            objBooks.searchByBookName();
                            break;
                        default:
                            System.out.println("Invalid Choice.");
                    }
                    break;
                case 4:
                    objBooks.displayAllBooks();
                    break;
                case 5:
                    Student s = new Student();
                    objStudent.addStudent(s);
                    break;
                case 6:
                    objStudent.showAllStudents();
                    break;
                case 7:
                    objStudent.checkOutBook(objBooks);
                    break;
                case 8:
                    objStudent.checkInBook(objBooks);
                    break;
                default:
                    System.out.println("Invalid Choice.Enter between 0 and 8.");
            }
        }while(choice != 0);
    }
}
