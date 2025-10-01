package data;

public class Endpoint {
    public static final String CLIENTS = "/api-clients";
    public static final String STATUS = "/status";
    public static final String PRODUCTS = "/products";
    public static final String PRODUCT_ID = PRODUCTS + "/{productId}";
    public static final String CARTS = "/carts";
    public static final String CART_ITEMS = CARTS + "/{cartId}/items";
    public static final String CART_ID = CARTS + "/{cartId}";
    public static final String ITEM_ID = CART_ITEMS + "/{itemId}";
    public static final String ORDERS = "/orders";
    public static final String ORDER_ID = ORDERS + "/{orderId}";

}
