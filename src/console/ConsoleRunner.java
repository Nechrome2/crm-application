package console;

import java.util.Scanner;

public class ConsoleRunner {

    private final CommandDispatcher dispatcher;
    private final Scanner scanner = new Scanner(System.in); // через system in переводит поток ввода(байты)

    public ConsoleRunner(CommandDispatcher dispatcher) {
        this.dispatcher = dispatcher;
    }

    public void run() {
        System.out.println("CRM запущена. Введите команду (help для списка)");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                continue;
            }

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Выход из CRM");
                break;
            }

            dispatcher.dispatch(input);
        }
    }
}
