package Project;

import java.util.Scanner;

public class LibraryManagement {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        Library lib = new Library();
        Queues q = new Queues();
        Stacks s = new Stacks();
        FileManager fm = new FileManager();
        fm.loadFromFile(lib);
lib.display();
        int ch;

        do{

            System.out.println("\n1 Add Book");
            System.out.println("2 Add Review");
            System.out.println("3 Search Book");
            System.out.println("4 Increase Demand");
            System.out.println("5 Delete Book");
            System.out.println("6 Total Books");
            System.out.println("7 Display Books");
            System.out.println("8 Sort by Priority");
            System.out.println("9 Add User to Queue");
            System.out.println("10 Process Request");
            System.out.println("11 Show Queue");
            System.out.println("12 Show Stack");
            System.out.println("13 Exit");

            ch = sc.nextInt();
            sc.nextLine();

            switch(ch){

            case 1:
                System.out.print("Title: ");
                String t = sc.nextLine();
                System.out.print("Author: ");
                String a = sc.nextLine();
                System.out.print("Copies: ");
                int c = sc.nextInt();
                sc.nextLine();
                lib.addBook(t,a,c);
                break;

            case 2:
                System.out.print("Title: ");
                String rt = sc.nextLine();
                int r[] = new int[3];
                for(int i=0;i<3;i++)
                    r[i] = sc.nextInt();
                sc.nextLine();
                lib.addReview(rt,r);
                break;

            case 3:
                System.out.print("Title: ");
                String st = sc.nextLine();
                BookNode b = lib.search(st);
                if(b != null)
                    System.out.println("Found | Copies: " + b.count);
                else
                    System.out.println("Not found");
                break;

            case 4:
                System.out.print("Title: ");
                lib.increaseDemand(sc.nextLine());
                break;

            case 5:
                System.out.print("Title: ");
                lib.deleteBook(sc.nextLine());
                break;

            case 6:
                lib.showTotalBooks();
                break;

            case 7:
                lib.display();
                break;

            case 8:
                lib.sortBooks();
                break;

            case 9:
                System.out.print("User: ");
                q.enqueue(sc.nextLine());
                break;

            case 10:
                System.out.print("Book: ");
                String bt = sc.nextLine();

                BookNode bk = lib.search(bt);
                String user = q.peek();

                if(bk == null){
                    System.out.println("Book not found");
                    break;
                }

                if(user == null){
                    System.out.println("No users waiting");
                    break;
                }

                if(bk.count <= 0){
                    System.out.println("Book not available");
                }else{
                    bk.count--;
                    System.out.println(user + " got the book");
                    s.push(user);
                    q.dequeue();
                }
                break;

            case 11:
                q.display();
                break;

            case 12:
                s.display();
                break;

            case 13:
                System.out.println("Exit");
                break;

            default:
                System.out.println("Invalid choice");
            }

        }while(ch != 13);
    }
}