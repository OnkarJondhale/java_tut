class A {
    int n;
    int counter;

    public A() {
        this(100);
    }

    public A(int n) {
        this.counter = 1;
        this.n = n;
    }

    synchronized void printEven() {
        while (counter <= n) {
            while (counter <= n && counter % 2 != 0) {
                try {
                    wait();
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    notifyAll();
                    return;
                }
            }

            if (counter > n) {
                notifyAll();
                return;
            }

            System.out.print(counter + " ");
            counter++;
            notifyAll();
        }
    }

    synchronized void printOdd() {
        while (counter <= n) {
            while (counter <= n && counter % 2 == 0) {
                try {
                    wait();
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    notifyAll();
                    return;
                }
            }

            if (counter > n) {
                notifyAll();
                return;
            }

            System.out.print(counter + " ");
            counter++;
            notifyAll();
        }
    }
}

class Main {
    public static void main(String[] args) {
        A obj = new A();
        Thread t1 = new Thread(obj::printEven);
        Thread t2 = new Thread(obj::printOdd);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }
}
