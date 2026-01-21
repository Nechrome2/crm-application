package console;

import service.OrderService;

public class CreateOrderCommand implements Command {

    private final OrderService orderService;

    public CreateOrderCommand(OrderService orderService) {
        this.orderService = orderService;
    }

    @Override
    public String name() {
        return "create-order-for-client";
    }

    @Override
    public void execute(String[] args) {
        if (args.length < 4) {
            System.out.println("Использование: create-order-for-client <clientId> <description> <price>");
            return;
        }

        try {
            int clientId = Integer.parseInt(args[1]);
            String description = args[2];
            double price = Double.parseDouble(args[3]);

            orderService.createOrder(clientId, description, price);
            System.out.println("Заказ успешно создан для клиента " + clientId);

        } catch (NumberFormatException e) {
            System.out.println("Ошибка: clientId и price должны быть числами.");
        } catch (Exception e) {
            System.out.println("Ошибка при создании заказа: " + e.getMessage());
        }
    }
}