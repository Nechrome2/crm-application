package console;

public class HelpCommand implements Command {

    @Override
    public String name() {
        return "help";
    }

    @Override
    public void execute(String[] args) {
        System.out.println("Доступные команды:");
        System.out.println("  add-client <имя> <email>           - добавить нового клиента");
        System.out.println("  print-all-clients                   - показать всех клиентов");
        System.out.println("  find-clients-by-name <имя>          - найти клиентов по имени");
        System.out.println("  find-client-by-id <id>              - найти клиента по ID");
        System.out.println("  create-order-for-client <clientId> <описание> <цена> - создать заказ для клиента");
        System.out.println("  show-client-orders <clientId>       - показать заказы клиента");
        System.out.println("  help                               - показать эту справку");
        System.out.println("  exit                               - выйти из программы");
    }
}