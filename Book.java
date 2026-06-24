public class Book{
String BookName ="";
int Price = 450;
    Book(String BookName){
        this.BookName = BookName;
        System.out.println(" Book Name : " + BookName);
        System.out.println(" Price : " + Price);
    }


    public static void main(String[] args){
        Book LearningBook = new Book("Java Programming");
    }
}