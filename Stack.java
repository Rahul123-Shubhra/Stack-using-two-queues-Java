import java.util.LinkedList;
import java.util.Queue;
public class Stack {

    Queue<Integer> q1 = new LinkedList<>();
    Queue<Integer> q2 = new LinkedList<>();

    public void push(int x){
        while(!q1.isEmpty()){
            q2.add(q1.peek());
            q1.remove();
        }
        q1.add(x);

        while(!q2.isEmpty()){
            q1.add(q2.peek());
            q2.remove();
        }
    }

    public int pop(){
        int ans  = q1.peek();
        q1.remove();
        return ans;
    }

    public int top(){
        int ans = q1.peek();
        return ans;
    }

    public int size() { return q1.size(); }

    public static void main(String [] args){
        Stack sc = new Stack();
        sc.push(1);
        sc.push(2);
        sc.push(123);
        sc.push(234);
        System.out.println(sc.top());
        sc.pop();
        System.out.println(sc.top());
    }
}
