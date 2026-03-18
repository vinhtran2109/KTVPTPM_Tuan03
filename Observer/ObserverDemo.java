import java.util.ArrayList;
import java.util.List;

interface Observer {
    void update(Subject subject);
}

abstract class Subject {
    private List<Observer> observers = new ArrayList<>();

    public void attach(Observer o) { observers.add(o); }
    public void detach(Observer o) { observers.remove(o); }
    public void notifyObservers() {
        for (Observer o : observers) o.update(this);
    }
}

class Stock extends Subject {
    private String symbol;
    private double price;

    public Stock(String symbol, double price) { this.symbol = symbol; this.price = price; }
    public String getSymbol() { return symbol; }
    public double getPrice() { return price; }

    public void setPrice(double price) { this.price = price; notifyObservers(); }
}

class Investor implements Observer {
    private String name;
    public Investor(String name) { this.name = name; }
    public void update(Subject subject) {
        if (subject instanceof Stock) {
            Stock s = (Stock) subject;
            System.out.println("Investor " + name + " notified: " + s.getSymbol() + " price = " + s.getPrice());
        }
    }
}

class Task extends Subject {
    private String title;
    private String status;

    public Task(String title) { this.title = title; this.status = "open"; }
    public String getTitle() { return title; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; notifyObservers(); }
}

class Member implements Observer {
    private String name;
    public Member(String name) { this.name = name; }
    public void update(Subject subject) {
        if (subject instanceof Task) {
            Task t = (Task) subject;
            System.out.println("Member " + name + " notified: Task " + t.getTitle() + " status = " + t.getStatus());
        }
    }
}

public class ObserverDemo {
    public static void main(String[] args) {
        Stock s = new Stock("ACME", 100);
        Investor i1 = new Investor("Alice");
        Investor i2 = new Investor("Bob");
        s.attach(i1);
        s.attach(i2);
        s.setPrice(101);

        Task t = new Task("Implement feature X");
        Member m1 = new Member("Carol");
        t.attach(m1);
        t.setStatus("in progress");
    }
}
