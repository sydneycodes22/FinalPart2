class Buffer {
    private int value = 0; 

    public synchronized void put(int v) {
        while (value != 0) {
            // *** Wait until the buffer is empty before producing ***
            // *** This prevents overwriting an unconsumed value ***
            try { wait(); } catch (InterruptedException e) {} 
        }
        value = v;
        System.out.println("Produced: " + value);
        // *** Notify the consumer that a new value is produced ***
        // *** This allows the consumer to wake up and consume the value ***
        notify();
    }

    public synchronized int take() {
        while (value == 0) {
            // *** Wait until the buffer has a value before consuming ***
            // *** This prevents consuming an empty buffer and ensures proper synchronization ***
            try { wait(); } catch (InterruptedException e) {}
        }
        int temp = value;
        value = 0; 
        System.out.println("Consumed: " + temp);
        // *** Notify the producer that the buffer is now empty and ready for the next value ***
        // *** This allows the producer to wake up and produce the next value ***
        notify();
        return temp;
    }
}
