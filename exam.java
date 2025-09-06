public class SimpleList {
    private int[] data;
    private int size;

    public SimpleList(int capacity) {
        data = new int[capacity];
        size = 0;
    }

  
    public void add(int value) {
        if (size < data.length) {
            data[size++] = value;
        } else {
            System.out.println("List is full!");
        }
    }

    
    public int peek() {
        if (size == 0) return -1;
        return data[0];
    }

   
    public int poll() {
        if (size == 0) return -1;
        int first = data[0];
        for (int i = 1; i < size; i++) {
            data[i - 1] = data[i];
        }
        size--;
        return first;
    }

    
    public int pop() {
        if (size == 0) return -1;
        return data[--size];
    }

    
    public void showList() {
        System.out.print("List: ");
        for (int i = 0; i < size; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        SimpleList list = new SimpleList(5);

        list.add(11);
        list.add(22);
        list.add(33);
        list.add(44);
        list.add(55);

        list.showList();
        System.out.println("Peek: " + list.peek());
        System.out.println("Poll: " + list.poll());
        list.showList();
        System.out.println("Pop: " + list.pop());
        list.showList();
    }
}