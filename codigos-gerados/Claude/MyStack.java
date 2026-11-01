import java.util.LinkedList;
import java.util.Queue;

class MyStack {

    private Queue<Integer> main;
    private Queue<Integer> aux;

    public MyStack() {
        this.main = new LinkedList<>();
        this.aux = new LinkedList<>();
    }

    public void push(int x) {
        aux.offer(x);
        while (!main.isEmpty()) {
            aux.offer(main.poll());
        }
        Queue<Integer> tmp = main;
        main = aux;
        aux = tmp;
    }

    public int pop() {
        return main.poll();
    }

    public int top() {
        return main.peek();
    }

    public boolean empty() {
        return main.isEmpty();
    }
}
