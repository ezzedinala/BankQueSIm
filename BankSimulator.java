import java.io.FileWriter;
import java.io.IOException;

public class BankSimulator {
    public static void main(String[] args) {
        int[] tellerOptions = {2, 3, 4};
        StringBuilder json = new StringBuilder("[\n");

        for (int t = 0; t < tellerOptions.length; t++) {
            int numTellers = tellerOptions[t];
            int simulationMinutes = 480;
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
                    if (tellerTimeRemaining[i] > 0) tellerTimeRemaining[i]--;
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
            System.out.printf("%d Tellers -> Served: %d | Waiting: %d | Avg Wait: %.2f mins%n",
                    numTellers, customersServed, line.size(), avgWait);

            json.append(String.format(
                "  {\"tellers\": %d, \"served\": %d, \"waiting\": %d, \"avgWait\": %.2f}%s\n",
                numTellers, customersServed, line.size(), avgWait,
                (t < tellerOptions.length - 1) ? "," : ""
            ));
        }

        json.append("]\n");

        try (FileWriter writer = new FileWriter("results.json")) {
            writer.write(json.toString());
        } catch (IOException e) {
            System.out.println("Error saving results.json");
        }
    }
}