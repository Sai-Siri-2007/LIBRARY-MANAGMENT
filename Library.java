package Project;

public class Library {

    BookNode head = null;
    int bookCounter = 100;
    int totalBooks = 0;

    public void addBook(String title, String author, int count){

        BookNode newNode = new BookNode(bookCounter++, title, author, count);

        if(head == null)
            head = newNode;
        else{
            BookNode temp = head;
            while(temp.link != null)
                temp = temp.link;
            temp.link = newNode;
        }

        totalBooks++;
        System.out.println("Book Added Successfully");
    }
    public void addBookFromFile(int id, String title, String author, int count, int demand){

        BookNode newNode = new BookNode(id, title, author, count);
        newNode.demand = demand;

        if(head == null)
            head = newNode;
        else{
            BookNode temp = head;
            while(temp.link != null)
                temp = temp.link;
            temp.link = newNode;
        }

        totalBooks++;

        if(id >= bookCounter)
            bookCounter = id + 1;
    }
    public BookNode search(String title){

        BookNode temp = head;

        while(temp != null){
            if(temp.title.equalsIgnoreCase(title))
                return temp;
            temp = temp.link;
        }

        return null;
    }

    public void addReview(String title, int r[]){

        BookNode b = search(title);

        if(b == null){
            System.out.println("Book not found");
            return;
        }

        b.review = r;
        System.out.println("Average Rating: "+b.averageReview());
    }

    public void increaseDemand(String title){

        BookNode b = search(title);

        if(b != null){
            b.demand++;
            System.out.println("Demand increased");
        } else{
            System.out.println("Book not found");
        }
    }

    public void deleteBook(String title){

        if(head == null){
            System.out.println("Library empty");
            return;
        }

        if(head.title.equalsIgnoreCase(title)){
            head = head.link;
            totalBooks--;
            System.out.println("Book Deleted");
            return;
        }

        BookNode temp = head;

        while(temp.link != null &&
              !temp.link.title.equalsIgnoreCase(title)){
            temp = temp.link;
        }

        if(temp.link == null){
            System.out.println("Book not found");
        }else{
            temp.link = temp.link.link;
            totalBooks--;
            System.out.println("Book Deleted");
        }
    }

    public void showTotalBooks(){
        System.out.println("Total Books: "+totalBooks);
    }

    public void sortBooks(){

        BookNode i,j;

        for(i=head;i!=null;i=i.link){
            for(j=head;j.link!=null;j=j.link){

                if(j.priorityScore() < j.link.priorityScore()){

                    int id=j.bookId; String t=j.title; String a=j.author;
                    int r[]=j.review; int d=j.demand; int c=j.count;

                    j.bookId=j.link.bookId;
                    j.title=j.link.title;
                    j.author=j.link.author;
                    j.review=j.link.review;
                    j.demand=j.link.demand;
                    j.count=j.link.count;

                    j.link.bookId=id;
                    j.link.title=t;
                    j.link.author=a;
                    j.link.review=r;
                    j.link.demand=d;
                    j.link.count=c;
                }
            }
        }

        System.out.println("Sorted by Priority");
    }

    public void display(){
        if(head == null){
            System.out.println("No books available");
            return;
        }

        BookNode temp = head;

        while(temp != null){
            System.out.println("\nTitle: "+temp.title);
            System.out.println("Author: "+temp.author);
            System.out.println("Copies: "+temp.count);
            System.out.println("Demand: "+temp.demand);
            System.out.println("Priority: "+temp.priorityScore());
            temp = temp.link;
        }
    }
}