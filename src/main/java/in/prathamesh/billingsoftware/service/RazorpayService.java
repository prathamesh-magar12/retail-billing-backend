package in.prathamesh.billingsoftware.service;

import com.razorpay.RazorpayException;
import in.prathamesh.billingsoftware.io.RazorpayOrderResponse;

public interface RazorpayService {

    RazorpayOrderResponse createOrder(Double amount, String currency) throws RazorpayException;
}
