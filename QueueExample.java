import java.util.LinkedList;

class MyQueue<T> {
    private LinkedList<T> queue;  // 使用 LinkedList 作為內部存放容器

    public MyQueue() {
        queue = new LinkedList<>();
    }

    // 入隊
    public void enqueue(T item) {
        queue.addLast(item);
    }

    // 出隊
    public T dequeue() {
        if (isEmpty()) {
            return null; // 或丟出例外也可以
        }
        return queue.removeFirst();
    }

    // 是否為空
    public boolean isEmpty() {
        return queue.isEmpty();
    }

    // 返回隊列大小
    public int size() {
        return queue.size();
    }
}

public class QueueExample {
    public static void main(String[] args) {
        MyQueue<Integer> intQueue = new MyQueue<>();
        intQueue.enqueue(10);
        intQueue.enqueue(20);
        intQueue.enqueue(30);

        System.out.println(intQueue.dequeue()); // 10
        System.out.println(intQueue.size());    // 2

        MyQueue<Person> personQueue = new MyQueue<>();
        personQueue.enqueue(new Person("Alice", 25));
        personQueue.enqueue(new Person("Bob", 30));

        System.out.println(personQueue.dequeue()); // Person{name='Alice', age=25}
    }
}

//我的Junit測試會測這個Object，這邊以下請不要修改
//---------------------------------------------------------------------------------
class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}
//---------------------------------------------------------------------------------