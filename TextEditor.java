import java.util.Scanner;
public class TextEditor {
    private StringBuilder document;
    private static class StackArray{
        private String[] stack;
        private int top;
        private static final int MAX_SIZE = 100;
        public StackArray(){
            stack = new String[MAX_SIZE];
            top = -1;
        }

        public void push(String data){
            if(top >= MAX_SIZE-1){
                System.out.println("Stack Overflow");
                return;
            }
            stack[++top] = data ;
        }

        public String pop(){
            if(isEmpty()){
                return null;
            }
            return stack[top-1];
        }

        public boolean isEmpty(){
            return top == -1;
        }
        public void clear(){
            top = -1;
        }
    }

    private StackArray undoStack;
    private StackArray redoStack;
    public TextEditor(){
        document = new StringBuilder();
        undoStack = new StackArray();
        redoStack = new StackArray();
    }

    public void makeChange(String change){
        undoStack.push(document.toString());
        document.append(change);
        redoStack.clear();
        System.out.println("change made");
        displayState();
    }

    public void undoAction(){
        if(undoStack.isEmpty()){
            redoStack.push(document.toString());
            document = new StringBuilder(undoStack.pop());
            System.out.println("Undo performed");
        }

        else{
            System.out.println("No more action to undo");
        }
        displayState();
    }
    
    public void redoAction(){
        if(undoStack.isEmpty()){
            undoStack.push(document.toString());
            document = new StringBuilder(redoStack.pop());
            System.out.println("redo performed");
        }
        else{
            System.out.println("No more action to redo");
        }
        displayState();
    }

    public void displayState(){
        System.out.println("Current Document State: "+document.toString()+" ");
    }
    public void runEditor(){
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("Menu");
            System.out.println("1.Make a change");
            System.out.println("2.undo");
            System.out.println("3.Redo");
            System.out.println("4.Display Document State");
            System.out.println("5.Exit");
            System.out.println("Enter your choice: ");
            String choice = sc.nextLine();
            switch (choice) {
                case "1":
                    System.out.println("enter text to add: ");
                    String chage = sc.nextLine();
                    makeChange(chage);
                    break;
                case "2":
                    undoAction();
                    break;

                case "3":
                    redoAction();
                    break;
                    
                case "4":
                    displayState();
                    break;
                case "5":
                    System.out.println("Exiting...");
                    sc.close();
                    return;
            
                default:
                    System.out.println("invalid choice. Try again.");
            }

        }
    }
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        editor.runEditor();
    }
}
