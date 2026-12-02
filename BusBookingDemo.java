class BusReservation {
    int seats = 1;

    void bookSeat(String name) {
        if (seats > 0) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
            seats--;
            System.out.println(name + " booked the seat");
        } else {
            System.out.println(name + ": Seat unavailable");
        }
    }

    synchronized void safeBookSeat(String name) {
        bookSeat(name);
    }
}

public class BusBookingDemo {
    public static void main(String[] args) throws InterruptedException {
        BusReservation b1 = new BusReservation();
        System.out.println("Without Synchronization:");
        Thread t1 = new Thread(() -> b1.bookSeat("Customer 1"));
        Thread t2 = new Thread(() -> b1.bookSeat("Customer 2"));
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Remaining seats: " + b1.seats);

        BusReservation b2 = new BusReservation();
        System.out.println("\nWith Synchronization:");
        Thread t3 = new Thread(() -> b2.safeBookSeat("Customer 1"));
        Thread t4 = new Thread(() -> b2.safeBookSeat("Customer 2"));
        t3.start();
        t4.start();
        t3.join();
        t4.join();
        System.out.println("Remaining seats: " + b2.seats);
    }
}
