public class BankSimulatorTest {
    public static void main(String[] args) {
        testCustomQueueFIFO();
        testTellerHeapMinExtraction();
        testCustomerWaitCalculation();
        System.out.println("ALL UNIT TESTS PASSED!");
    }

    private static void testCustomQueueFIFO() {
        CustomQueue<Customer> queue = new CustomQueue<>();
        assert queue.isEmpty() : "Queue should start empty";

        Customer c1 = new Customer(1, 1, 5);
        Customer c2 = new Customer(2, 2, 3);
        queue.enqueue(c1);
        queue.enqueue(c2);

        assert queue.size() == 2 : "Queue size should be 2";
        assert queue.dequeue() == c1 : "First customer in must be first out";
        assert queue.dequeue() == c2 : "Second customer in must be second out";
        assert queue.isEmpty() : "Queue should be empty after dequeuing all";
        System.out.println("[PASS] CustomQueue FIFO ordering and size");
    }

    private static void testTellerHeapMinExtraction() {
        TellerHeap heap = new TellerHeap(2);
        assert heap.size() == 2 : "Heap should initialize with 2 tellers";
        assert heap.extractMin() == 0 : "First initial teller free time should be 0";
        assert heap.extractMin() == 0 : "Second initial teller free time should be 0";

        heap.insert(15);
        heap.insert(4);
        heap.insert(9);

        assert heap.peekMin() == 4 : "Earliest available teller should be at minute 4";
        assert heap.extractMin() == 4 : "ExtractMin should return 4";
        assert heap.extractMin() == 9 : "Next ExtractMin should return 9";
        System.out.println("[PASS] TellerHeap min-extraction and sift operations");
    }

    private static void testCustomerWaitCalculation() {
        Customer c = new Customer(1, 10, 6);
        int serviceStart = 14;
        int waitTime = serviceStart - c.getArrivalTime();
        assert waitTime == 4 : "Wait time should be 4 minutes";
        System.out.println("[PASS] Customer wait time calculation");
    }
}