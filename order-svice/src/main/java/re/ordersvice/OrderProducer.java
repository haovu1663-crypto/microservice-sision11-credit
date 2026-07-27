package re.ordersvice;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderProducer {
    private final KafkaTemplate<String,String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public void sendOrderEvent(String orderId, String customerName, String customerEmail, BigDecimal totalAmount) {
        OrderEvent orderEvent = new OrderEvent();
        orderEvent.setOrderId(orderId);
        orderEvent.setCustomerName(customerName);
        orderEvent.setCustomerEmail(customerEmail);
        orderEvent.setTotalAmount(totalAmount);

        log.info("Sending order event to Kafka with orderId : {}", orderId);
        //chuyển object sang string
        String orderEventJson = objectMapper.writeValueAsString(orderEvent);
        kafkaTemplate.send("order-events-topic", orderId, orderEventJson);
        log.info("Send event successfully !!!!");
    }
}
