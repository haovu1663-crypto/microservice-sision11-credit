package re.notificationservice;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class OrderEvent {
    private  String  orderId;
    private String customerName;
    private String customerEmail;
    private LocalDateTime creationDate=LocalDateTime.now();
    private BigDecimal totalAmount;
}
