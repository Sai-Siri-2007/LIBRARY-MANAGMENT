package Project;

public class Stacks {

    String stack[] = new String[10];
    int top=-1;

    public void push(String name){

        if(top==9){
            System.out.println("Stack Full");
            return;
        }

        stack[++top]=name;
    }

    public void display(){

        if(top==-1){
            System.out.println("No served users");
            return;
        }

        for(int i=top;i>=0;i--)
            System.out.println(stack[i]);
    }
}