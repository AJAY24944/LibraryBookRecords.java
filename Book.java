public class Book {
    static String LibraryName = "City Public Library";
    String  BookTitle;
    String BookAuthor;
    public void displayDetails(){
        System.out.println("Library Name :" + LibraryName);
        System.out.println("Book Title :" + BookTitle);
        System.out.println("Book Author :" +  BookAuthor);
        System.out.println("-------------------------------");
    }
    public static void main(String[] args) {
        Book lib1 = new Book();
        Book lib2 = new Book();

        lib1.BookTitle = "The Great Gatsby";
        lib1.BookAuthor = "F. Scott Fitzgerald";

        lib2.BookTitle =" 1984";
        lib2.BookAuthor ="George Orwell";


        lib1.displayDetails();
        lib2.displayDetails();
    }
}
