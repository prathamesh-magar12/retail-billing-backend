package in.prathamesh.billingsoftware.controller;

import com.razorpay.RazorpayException;
import in.prathamesh.billingsoftware.io.OrderResponse;
import in.prathamesh.billingsoftware.io.PaymentRequest;
import in.prathamesh.billingsoftware.io.PaymentVerificationRequest;
import in.prathamesh.billingsoftware.io.RazorpayOrderResponse;
import in.prathamesh.billingsoftware.service.OrderService;
import in.prathamesh.billingsoftware.service.RazorpayService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final RazorpayService razorpayService;
    private final OrderService orderService;

    @PostMapping("/create-order")
    @ResponseStatus(HttpStatus.CREATED)
    public RazorpayOrderResponse createRazorpayOrder(@RequestBody PaymentRequest request) throws RazorpayException {
        return razorpayService.createOrder(request.getAmount(), request.getCurrency());
    }

    @PostMapping("/verify")
    public OrderResponse verifyPayment(@RequestBody PaymentVerificationRequest request) {
        return orderService.verifyPayment(request);
    }
}
