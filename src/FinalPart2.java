public class FinalPart2 {
    public static void main(String[] args) {
        Buffer buffer = new Buffer();
        new Producer(buffer).start();
        new Consumer(buffer).start();
    }
}

// ** Reader's Note: **
// Final part 2 
// Producer-Consumer principle for concurrent programming:
// - The producer generates data and puts it into a buffer.
// - The producer must wait if the buffer is full before producing more data.
// - The consumer takes data from the buffer and processes it.
// - The consumer must wait if the buffer is empty before consuming data.
// - The buffer is shared between the producer and consumer and synchronization is required to
//  ensure that the producer does not overwrite unconsumed data and the consumer does not consume from an empty buffer.
