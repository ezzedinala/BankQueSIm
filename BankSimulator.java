public class BankSimulator {
    public static void main(String[] args) {
        int simulationMinutes = 480;
        int numTellers = 3;
        double arrivalProbability = 0.35;

        CustomQueue<Customer> line = new CustomQueue<>();
        int[] tellerTimeRemaining = new int[numTellers];

        int customerIdCounter = 1;
        int customersServed = 0;
        int totalWaitTime = 0;

        for (int minute = 0; minute < simulationMinutes; minute++) {
            if (Math.random() < arrivalProbability) {
                int serviceDuration = 2 + (int) (Math.random() * 5);
                line.enqueue(new Customer(customerIdCounter++, minute, serviceDuration));
            }

            for (int i = 0; i < numTellers; i++) {
                if (tellerTimeRemaining[i] > 0) {
                    tellerTimeRemaining[i]--;
                }
            }

            for (int i = 0; i < numTellers; i++) {
                if (tellerTimeRemaining[i] == 0 && !line.isEmpty()) {
                    Customer next = line.dequeue();
                    next.setStartServiceTime(minute);
                    totalWaitTime += next.getWaitTime();
                    tellerTimeRemaining[i] = next.getServiceDuration();
                    customersServed++;
                }
            }
        }

        double avgWait = customersServed > 0 ? (double) totalWaitTime / customersServed : 0.0;
        System.out.println("=== Simulation Results (" + numTellers + " Tellers) ===");
        System.out.println("Customers Served: " + customersServed);
        System.out.println("Customers Still Waiting: " + line.size());
        System.out.printf("Average Wait Time: %.2f minutes%n", avgWait);
    }
}