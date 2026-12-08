package in.strikes.SpringBootCoreDemo2;

import org.springframework.stereotype.Component;

@Component
public class PaymentService {

    void pay(){
        System.out.println("Payment Done");
    }
}
