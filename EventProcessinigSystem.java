
import java.util.Scanner;
class EventQueue {
    private String[] queue;
    private int front;
    private int rear;
    private int capacity;

    public EventQueue(int size){
        capacity = size;
        queue = new String[capacity];
        front =-1;
        rear = -1;

    }

    public void addEvent(String event){
        if((rear + 1)% capacity == front){
            System.out.println("Queue is full. cannot add new event");
            return;

        }
        if(front == -1){
            front = 0;
        }
        rear = (rear + 1)%capacity;
        queue[rear] = event;
        System.out.println("event added " + event);
    }
    public void processNextEvent(){
        if(front == -1){
            System.out.println("No event to process.");
            return;
        }
        String event = queue[front];
        System.out.println("processs event "+event );

        if(front == rear){
            front = -1;
            rear = -1;

        }
        else{
            front = (front + 1) % capacity;
        }
    }

    public void displayPendingEvents(){
        if(front == -1){
            System.out.println("no Pending event");
            return;
        }
        System.out.println("pending event ");
        int i = front;
        while (true) {
            System.out.println("-" +queue[i]);
            if(i == rear)break;
            i = (i + 1 ) % capacity;
        }
    }


    public void canelEvent(String event){
        if(front == -1){
            System.out.println("no event to cancel. ");
            return;
        }
        int i = front;
        boolean found = false;
        while (true) {
            if(queue[i].equals(event)){
                found = true;
                break;
            }
            
            if(i == rear) break;
            i = (i + 1 ) % capacity;
        }
        if(!found){
            System.out.println("event not found in queue");
            return;
        }
        while(i != rear){
            int next = ( i + 1 ) % capacity;
            queue[i] = queue[next];
            i = next; 
        }
        if(front == rear){
            front = -1;
            rear = -1;

        }
        else{
            rear = (rear - 1 + capacity) % capacity;
        }
        System.out.println("event cancel"+event);
    }
}

public class EventProcessinigSystem
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        EventQueue eq = new EventQueue(10);

        while (true) 
        {
            System.out.println("\n1.Add Event");
            System.out.println("2. Process next Event");
            System.out.println("3. Display Pending Event");
            System.out.println("4. Cancel event");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) 
            {
                case 1:
                    System.out.println("enter evnt description");
                    String event = sc.nextLine();
                    eq.addEvent(event);
                    break;

                case 2:
                    eq.processNextEvent();
                    break;

                case 3:
                    eq.displayPendingEvents();
                    break;

                case 4:
                    System.out.println("Enter event description to cancel: ");
                    String cancelEvent = sc.nextLine();
                    eq.canelEvent(cancelEvent);
                    break;

                case 5:
                    System.out.println("exiting system.");
                    System.exit(0);
            
                default:
                    System.out.println("inlvalid choice . try again");
            }
        }
    }
} 

    

