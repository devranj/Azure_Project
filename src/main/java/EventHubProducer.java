//import com.azure.messaging.eventhubs.EventHubProducerClient;
//import com.azure.messaging.eventhubs.EventHubProducerClientBuilder;
//import com.azure.messaging.eventhubs.EventData;
//import com.azure.messaging.eventhubs.EventDataBatch;
//
//public class EventHubProducer {
//    private static final String connectionString = "<Your Event Hub Connection String>";
//    private static final String eventHubName = "<Your Event Hub Name>";
//
//    public static void main(String[] args) {
//        // Create a producer client to send data to Event Hub
//        EventHubProducerClient producer = new EventHubProducerClientBuilder()
//                .connectionString(connectionString, eventHubName)
//                .buildClient();
//
//        try {
//            // Create an EventDataBatch to group events together
//            EventDataBatch batch = producer.createBatch();
//
//            // Add events to the batch
//            String message = "Sample Event Data";
//            EventData eventData = new EventData(message.getBytes());
//
//            if (batch.tryAdd(eventData)) {
//                System.out.println("Event added to batch: " + message);
//            } else {
//                System.out.println("Event too large to fit in the batch.");
//            }
//
//            // Send the batch of events to Event Hub
//            producer.send(batch);
//            System.out.println("Events sent to Event Hub.");
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        } finally {
//            // Close the producer client
//            producer.close();
//        }
//    }
//}
