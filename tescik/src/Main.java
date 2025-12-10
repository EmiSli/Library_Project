import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;



public class Main{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        ArrayList<Books> booksTab = JsonUtils.loadBooks();

        //Initializes default book list.
        if(booksTab.isEmpty()) {
            booksTab.add(new Books("Harry Potter and the Philosopher's Stone", true));
            booksTab.add(new Books("Harry Potter and the Chamber of Secrets", true));
            booksTab.add(new Books("Harry Potter and the Prisoner of Azkaban", true));
            booksTab.add(new Books("Harry Potter and the Goblet of Fire", true));
            booksTab.add(new Books("Harry Potter and the Order of the Phoenix", true));
            booksTab.add(new Books("Harry Potter and the Half-Blood Prince", true));
            booksTab.add(new Books("Harry Potter and the  Deathly Hallows", true));
            JsonUtils.saveBooks(booksTab);
        }

        System.out.println(drawline());
        System.out.println("                                          Library");
        System.out.println(drawline());


        while(true){

            //Available choices.
            System.out.println("Do you want to borrow or return a book?\n 1 - borrow, 2 - return, 3 - exit");
            Character answer1;
            answer1=input.next().charAt(0);
            int number_of_book;
            String answer2;

            //First choice - borrowing a book.
            if(answer1=='1'){
                //If there are no books available.
                if(IsAvailable(booksTab)==false){
                    System.out.println("There are no books to borrow\n");
                    continue;
                }else{
                    //Showing the available books.
                    show_available_books(booksTab);

                    System.out.println("Select number of book you want to check out: ");


                    //Correct selection of the book number.
                    while(true){

                        if(input.hasNextInt()==true){
                            number_of_book= input.nextInt();
                            while(ChooseAvailable(booksTab, number_of_book)!=true) {

                                System.out.println("Invalid selection. Please choose available number: ");
                                number_of_book= input.nextInt();

                            }
                            break;

                        }else{
                            System.out.println("Invalid selection. Please choose available number: ");
                            input.next();
                        }

                    }

                    //Book borrowing form.
                    form(input, number_of_book, booksTab);

                    //Option to end the program.
                    while(true){
                        System.out.println("\nDo you want to exit? WARNING! All data about the borrowed books will be restored to the initial state.\nyes/no");

                        answer2 = input.nextLine();
                        if (answer2.equalsIgnoreCase("yes")) {
                            JsonUtils.reset();
                            return;
                        }else if(answer2.equalsIgnoreCase("no")){
                            break;
                        }else{
                            System.out.println("Invalid input. Please enter yes/no: ");
                        }
                    }



                }

            //Second choice - returning a book.
            }else if(answer1=='2'){

                String Name, LastName;

                input.nextLine();

                //Identyfication of the first name.
                System.out.println(" Name: ");
                while(true){
                    Name=input.nextLine();
                    if(Name.matches("[A-Za-zĄśĆćĘęŁłŃńÓóŚśŻżŹź ]+")){
                        break;
                    }else{
                        System.out.println("Invalid input. Please enter letters only: ");
                    }
                }
                //Identyfication of the last name.
                System.out.println(" Last name: ");
                while(true){
                    LastName=input.nextLine();
                    if(LastName.matches("[A-Za-zĄśĆćĘęŁłŃńÓóŚśŻżŹź ]+")){
                        break;
                    }else{
                        System.out.println("Invalid input. Please enter letters only: ");
                    }
                }

                String FullName = Name+" "+LastName;

                //Checking whether the person has any borrowed books. If so, it list them.
                ArrayList<Integer> OwnedBooks = IndexesOfXBooks(booksTab, FullName);

                if(OwnedBooks.isEmpty()){
                    System.out.println("You have no borrowed books.");

                }else{
                    System.out.println("Your borrowed books: ");
                    for(int i=0; i<OwnedBooks.size(); i++){
                        Books book= booksTab.get(OwnedBooks.get(i));
                        System.out.println((i+1)+". "+book.title);
                    }
                    //Function for returning books.
                    returnBook(input, OwnedBooks, booksTab);
                }
                //Option to end the program.
                System.out.println("\nDo you want to exit? WARNING! All data about the borrowed books will be restored to the initial state.\nyes/no");
                answer2 = input.nextLine();
                if (answer2.equalsIgnoreCase("yes")) {
                    JsonUtils.reset();
                    break;
                }
                //Third choice - exiting the program.
            } else if (answer1 == '3') {

                System.out.println("\nDo you want to exit? WARNING! All data about the borrowed books will be restored to the initial state.\nyes/no");
                input.nextLine();
                while(true){

                    answer2 = input.nextLine();
                    if (answer2.equalsIgnoreCase("yes")) {
                        JsonUtils.reset();
                        return;
                    } else if(answer2.equalsIgnoreCase("no")){

                    }else{
                         System.out.println("Invalid selection. Please enter yes/no: \n");
                    }
                }
            }else{
                System.out.println("Invalid selection. Please enter yes/no: \n");
            }
        }
    }
    //Function to draw line.
    public static String drawline(){
        return "-".repeat(100);
    }
    //Function to check is there any available books.
    public static boolean IsAvailable(ArrayList<Books> booksTab){
        for(Books book : booksTab){
            if(book.status==true) {
                return true;
            }
        }
        return false;
    }
    //Function to show available books.
    private static void show_available_books(ArrayList<Books> booksTab){

        System.out.println("Avaliable books: \n");
        int i = 1;
        for (Books book : booksTab) {
            if (book.status == true) {
                System.out.println(i++ + ". " + book.title);
            }
        }

        System.out.println("\n" + drawline() + "\n");
    }
    //Function to chooce available book.
    public static boolean ChooseAvailable(ArrayList<Books> booksTab, int selectedNumber){
        int currentNumber=0;
        for(int i=0; i<booksTab.size(); i++){
            if(booksTab.get(i).status==true){
                currentNumber++;
                if(currentNumber==selectedNumber){
                    return true;
                }
            }
        }
        return false;
    }

    //Function to collect data and borrow book.
    public static void form(Scanner input, int bookNumber, ArrayList<Books> bookTab){
        String name, lastName, confirm;

        input.nextLine();

        System.out.println("\nName: ");
        while(true){

            if(input.hasNextLine()==false){
                System.out.println("Invalid input. Please enter letters only: ");
            }

            name= input.nextLine();
            if(name.matches("[A-Za-z]+")){
                break;
            }else{
                System.out.println("Invalid input. Please enter letters only: ");
            }
        }


        System.out.println("\nLast name: ");
        while(true){
            if(input.hasNextLine()==false){
                System.out.println("Invalid input. Please enter letters only: ");
            }
            lastName= input.nextLine();
            if(lastName.matches("[A-Za-z]+")){
                break;
            }else{
                System.out.println("Invalid input. Please enter letters only: ");
            }
        }
        String FullName= name + " " + lastName;
        ArrayList<Integer> AbleToBorrow = IndexesOfXBooks(bookTab, FullName);
        //Limitation to a maximum of 3 books for borrowing.
        if(AbleToBorrow.size()>=3){
            System.out.println("You already have 3 borrowed books. You cannot borrow more than 3 books.");
            return;
        }


        System.out.println("\nNumber of book you selected: "+ bookNumber);
        System.out.println("\nDo you confirm the book loan? Yes/No: ");

        do{
            confirm=input.nextLine();
            //Confirmation of book borrowing.
            if(confirm.equalsIgnoreCase("Yes")){

                System.out.println("\nYou have succssefully check out the book!");

                Books selectesBook = null;
                int currentNumberOfBook = 0;

                for(Books book : bookTab){
                    if(book.status==true) {
                        currentNumberOfBook++;
                        if(bookNumber==currentNumberOfBook){
                            selectesBook=book;
                            break;
                        }
                    }
                }
                //Setting data in JSON for a borrowed book.
                if(selectesBook!=null){
                    selectesBook.status = false;
                    selectesBook.borrowedBy = name + " " + lastName;
                    JsonUtils.saveBooks(bookTab);
                }

                break;
            //Denial of book borrowing.
            }else if(confirm.equalsIgnoreCase("No")){
                System.out.println("\nBook checkout canceled.");
                break;
            }else{
                System.out.println("\nInvalid answer, please choose yes or no: ");
            }
        }
        while(true);


    }
    //Function to check how many books someone has borrowed.
    public static ArrayList<Integer> IndexesOfXBooks(ArrayList<Books> booksTab, String fullname){
        ArrayList<Integer> OwnedBooks = new ArrayList<>();

        for(int i=0; i<booksTab.size(); i++){
            Books book=booksTab.get(i);
            if(book.status==false && book.borrowedBy.equals(fullname)){
                OwnedBooks.add(i);
            }
        }

        return OwnedBooks;
    }
    //Function to return a book.
    public static void returnBook( Scanner input, ArrayList<Integer> OwnedBooks, ArrayList<Books> bookTab){

        System.out.println("Select number of book you want to return: ");
        int NumberOfBook= input.nextInt();

        if(NumberOfBook<1||NumberOfBook>OwnedBooks.size()){
            while(NumberOfBook<1||NumberOfBook>OwnedBooks.size()){
                System.out.println("Invalid selection. Please choose available number: ");
                NumberOfBook= input.nextInt();
            }
        }
            System.out.println("\nDo you confirm the book return? Yes/No: ");

            String confirm;
            input.nextLine();
            do{
                confirm=input.nextLine();
                if(confirm.equalsIgnoreCase("Yes")){

                    System.out.println("\nYou have succssefully return the book!");
                    Books selectesBook = bookTab.get(OwnedBooks.get(NumberOfBook-1));
                    selectesBook.status = true;
                    selectesBook.borrowedBy = null;
                    JsonUtils.saveBooks(bookTab);
                    break;

                }else if(confirm.equalsIgnoreCase("No")){
                    System.out.println("\nBook return canceled.");
                    break;
                }else{
                    System.out.println("\nInvalid answer, please choose yes or no: ");
                }
            }
            while(true);


    }





}