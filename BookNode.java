package Project;

public class BookNode {

    int bookId;
    String title;
    String author;
    int review[] = new int[3];
    int demand;
    int count;
    BookNode link;

    public BookNode(int id, String t, String a, int c){
        bookId = id;
        title = t;
        author = a;
        count = c;
        demand = 0;
        link = null;
    }

    public int averageReview(){
        int sum = 0;
        for(int i=0;i<3;i++)
            sum += review[i];
        return sum/3;
    }

    public int priorityScore(){
        return averageReview() + demand;
    }
}