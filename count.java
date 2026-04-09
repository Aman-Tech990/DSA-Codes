class Ticket {
    int tickets = 1;

    synchronized void book(String name) {
        if (tickets > 0) {
            System.out.println(name + "is booking ticket");
            tickets--;
        } else {
            System.out.println("Ticket Unavailable");
        }
    }

}

class User extends Thread {
    
    Ticket t;
    String name;

    User(Ticket t, String name) {
        this.t = t;
        this.name = name;
    }

    @Override
    public void run() {
        t.book(name);
    }

}

public class count {
    public static void main(String[] args) {
        Ticket t = new Ticket();

        User u1 = new User(t, "Aman");
        User u2 = new User(t, "Rahul");

        u1.start();
        u2.start();
    }
}