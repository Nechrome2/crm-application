package console;

import java.util.HashMap;
import java.util.Map;

public class CommandDispatcher {

    private final Map<String, Command> commands = new HashMap<>();

    public void register(Command command) {
        commands.put(command.name(), command);
    }

    public void dispatch(String input) {
        String[] parts = input.split("\\s+");
        String commandName = parts[0];

        Command command = commands.get(commandName);

        if (command == null) {
            System.out.println("Неизвестная команда");
            return;
        }

        command.execute(parts);
    }
}
