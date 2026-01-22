import java.util.Scanner;

public class books {
    book theBooks[] = new book[50];
    public static int totalBooks;

    Scanner sc = new Scanner(System.in);

    public int compareBookObjects(book b1, book b2){
        if(b1.bookName.equalsIgnoreCase(b2.bookName)){
            System.out.println("Book of this name already exists.");
            return 0;
        }
        if(b1.sno == b2.sno){
            System.out.println("Book with same serial number already exists.");
            return 0;
        }
        return 1;
    }

    public void addBook(book b){
        for(int i=0;i<totalBooks;i++){
            if(compareBookObjects(theBooks[i],b)==0){
                return;
            }
        }
        if(totalBooks<50){
            theBooks[totalBooks++] = b;
        }
        else {
            System.out.println("No more space.");
        }
    }

    public void searchBySno(){
        System.out.println( "\t\t\t\tSEARCH BY SERIAL NUMBER\n");
        int sno;
        System.out.println("Enter Serial Number of book to search");
        sno = sc.nextInt();

        int flag = 0;
        System.out.println("S.No\t\tBook Name\t\tAuthor Name\t\tQuantity\n");
        for(int i=0;i<totalBooks;i++){
            if(theBooks[i].sno == sno){
                flag = 1;
                System.out.println(theBooks[i].sno+"\t\t"+theBooks[i].bookName+"\t\t"+theBooks[i].authorName+"\t\t"+theBooks[i].bookQty);
            }
        }
        if(flag==0){
            System.out.println("No such book exists.");
        }
    }

    public void searchByAuthorName(){
        System.out.println( "\t\t\t\tSEARCH BY AUTHOR NAME\n");
        String authorName;
        System.out.println("Enter Author Name to search");
        authorName = sc.nextLine();

        int flag = 0;
        System.out.println("S.No\t\tBook Name\t\tAuthor Name\t\tQuantity\n");
        for(int i=0;i<totalBooks;i++){
            if(theBooks[i].authorName.equalsIgnoreCase(authorName)){
                flag = 1;
                System.out.println(theBooks[i].sno+"\t\t"+theBooks[i].bookName+"\t\t"+theBooks[i].authorName+"\t\t"+theBooks[i].bookQty);
            }
        }
        if(flag==0){
            System.out.println("No such book exists.");
        }
    }

    public void displayAllBooks(){
        System.out.println( "\t\t\t\tDISPLAYING ALL BOOKS\n");
        System.out.println("S.No\t\t\t\tBook Name\t\t\t\tAuthor Name\t\t\t\tQuantity\n");
        for(int i=0;i<totalBooks;i++){
            System.out.println(theBooks[i].sno+"\t\t\t\t"+theBooks[i].bookName+"\t\t\t\t"+theBooks[i].authorName+"\t\t\t\t"+theBooks[i].bookQty);
        }
    }

    public void updateBookQty(){
        System.out.println("\t\t\t\tUPDATE QUANTITY OF A BOOK\n");
        System.out.println("Enter Serial Number of book to update");

        int sno = sc.nextInt();
        for (int i = 0; i < totalBooks; i++) {
            if(theBooks[i].sno == sno){
                System.out.println("Enter No of books to be added:");
                int addQty = sc.nextInt();
                theBooks[i].bookQty += addQty;
                return;
            }
        }
    }
    public void dispMenu()
    {

        // Displaying menu
        System.out.println(
                "----------------------------------------------------------------------------------------------------------");
        System.out.println("Press 0 to Exit Application.");
        System.out.println("Press 1 to Add new Book.");
        System.out.println(
                "Press 2 to Upgdate Quantity of a Book.");
        System.out.println("Press 3 to Search a Book.");
        System.out.println("Press 4 to Show All Books.");
        System.out.println("Press 5 to Register Student.");
        System.out.println(
                "Press 6 to Show All Registered Students.");
        System.out.println("Press 7 to Check Out Book. ");
        System.out.println("Press 8 to Check In Book");
        System.out.println(
                "-------------------------------------------------------------------------------------------------------");
    }

    public int isAvailable(int sno){
        for (int i = 0; i < totalBooks; i++) {
            if(theBooks[i].sno == sno){
                if(theBooks[i].bookQty > 0){
                    System.out.println("Book is available");
                    return i;
                }
                System.out.println("Book is not available");
                return -1;
            }
        }
        return -1;
    }

    public book checkOutBook(){
        System.out.println("Enter Serial Number of book to check out");
        int sno = sc.nextInt();
        int bookIndex = isAvailable(sno);
        if(bookIndex != -1){
            theBooks[bookIndex].bookQty--;
            return theBooks[bookIndex];
        }
        return null;
    }

    public void checkInBook(book b){
        for(int i=0;i<totalBooks;i++){
            if(b.equals(theBooks[i])){
                theBooks[i].bookQty++;
                return;
            }
        }
    }

    public void searchByBookName() {
        System.out.println( "\t\t\t\tSEARCH BY BOOK NAME\n");
        String bookName;
        System.out.println("Enter Book Name to search");
        bookName = sc.nextLine();
        for(int i=0;i<totalBooks;i++){
            if(theBooks[i].bookName.equalsIgnoreCase(bookName)){
                System.out.println(theBooks[i].sno+"\t\t"+theBooks[i].bookName+"\t\t"+theBooks[i].authorName+"\t\t"+theBooks[i].bookQty);
            }
        }
    }
}
