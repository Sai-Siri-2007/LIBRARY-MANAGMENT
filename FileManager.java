package Project;

import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class FileManager {

    // 🔥 LOAD FROM FILE
    public void loadFromFile(Library lib){

        try{
            File file = new File("books.txt");
            System.out.println("Looking here: " + file.getAbsolutePath());
            System.out.println("Exists: " + file.exists());
            if(!file.exists()){
                System.out.println("books.txt not found");
                return;
            }

            Scanner sc = new Scanner(file);

            while(sc.hasNextLine()){

                String parts[] = sc.nextLine().split(",");

                if(parts.length < 5) continue;

                int id = Integer.parseInt(parts[0]);
                String title = parts[1];
                String author = parts[2];
                int count = Integer.parseInt(parts[3]);
                int demand = Integer.parseInt(parts[4]);

                lib.addBookFromFile(id,title, author, count,demand);
            }

            sc.close();
            System.out.println("Data loaded from file");

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    // 🔥 WRITE TO FILE
    public void writeToFile(Library lib){

        try{
            FileWriter fw = new FileWriter("books.txt");

            BookNode temp = lib.head;

            while(temp != null){

                fw.write(temp.bookId + "," +
                         temp.title + "," +
                         temp.author + "," +
                         temp.count + "," +
                         temp.demand + "\n");

                temp = temp.link;
            }

            fw.close();
            System.out.println("Data saved to file");

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}