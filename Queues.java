package Project;

public class Queues {

    String queue[] = new String[10];
    int front=-1, rear=-1;

    public void enqueue(String name){

        if(rear==9){
            System.out.println("Queue Full");
            return;
        }

        if(front==-1) front=0;

        queue[++rear]=name;
        System.out.println(name+" added to queue");
    }

    public String peek(){
        if(front==-1 || front>rear) return null;
        return queue[front];
    }

    public void dequeue(){
        if(front==-1 || front>rear){
            System.out.println("Queue Empty");
            return;
        }
        front++;
    }

    public void display(){

        if(front==-1 || front>rear){
            System.out.println("No users");
            return;
        }

        for(int i=front;i<=rear;i++)
            System.out.println(queue[i]);
    }
}

