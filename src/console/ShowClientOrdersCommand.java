package console;

import service.OrderService;
import domain.Order;
import java.util.List;

public class ShowClientOrdersCommand implements Command {

    private final OrderService orderService;

    public ShowClientOrdersCommand(OrderService orderService) {
        this.orderService = orderService;
    }

    @Override
    public String name() {
        return "show-client-orders";
    }

    @Override
    public void execute(String[] args) {
        if (args.length != 2) {
            System.out.println("Использование: show-client-orders <clientId>");
            return;
        }

        try {
            int clientId = Integer.parseInt(args[1]);
            List<Order> orders = orderService.findOrdersByClientId(clientId);

            if (orders.isEmpty()) {
                System.out.println("У клиента " + clientId + " нет заказов.");
            } else {
                System.out.println("Заказы клиента " + clientId + ":");
                for (Order order : orders) {
                    System.out.println("ID: " + order.id +
                                     ", Описание: " + order.description +
                                     ", Цена: " + order.price);
                }
            }

        } catch (NumberFormatException e) {
            System.out.println("Ошибка: clientId должен быть числом.");
        }
    }
}