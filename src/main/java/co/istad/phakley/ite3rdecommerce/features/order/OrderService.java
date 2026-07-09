package co.istad.phakley.ite3rdecommerce.features.order;


import co.istad.phakley.ite3rdecommerce.features.order.dto.CreateOrderRequest;
import co.istad.phakley.ite3rdecommerce.features.order.dto.OrderResponse;

public interface OrderService {

    OrderResponse createNew(CreateOrderRequest createOrderRequest);

}