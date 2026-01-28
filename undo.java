import java.util.Scanner;
public class undo{
    private StringBuilder doc;
    private  final class StackArray{
        private int top;
        private String[] stack;
        private static final int size = 100;
        public StackArray(){
            stack = new String[size];
            top = -1 ;
        }

        public void push(String data){
            if(top >= size-1){
                System.out.println('Overflow');
            }
            stack[++top] = data;

        }
        public void pop(){
            if(top == -1){
                System.out.println('underflow');
            }
            return stack[top-1];

        }
        public boolean isEmpty(){
            return top == -1;
        }

        public int clear(){
            return top = -1;
        }
        private StackArray undoStack;
        private StackArray redoStack;
        public TextEditor(){
        

        public static void main(String[] args) {
            while(true){
                System.out.println('add undo redo display');
                Scanner sc = new Scanner(System.in);
                int choice = sc.nextInt
                switch (choice) {
                    case 1:
                        
                        break;

                    case 2:
                        break;

                    case 3:
                        break;

                    case 4:
                        break;
                
                    default:
                        break;
                }
            }
        }

        }

    }
}