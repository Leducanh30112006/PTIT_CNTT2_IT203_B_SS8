package BTVN.Bai3;

import java.util.Stack;
import java.util.HashMap;
import java.util.Map;

class RemoteControl {
    private Map<Integer, Command> buttons = new HashMap<>();
    private Stack<Command> history = new Stack<>();

    public void setCommand(int slot, Command command) {
        buttons.put(slot, command);
        System.out.println("Đã gán " + command.getClass().getSimpleName() + " cho nút " + slot);
    }

    public void pressButton(int slot) {
        if (buttons.containsKey(slot)) {
            Command cmd = buttons.get(slot);
            cmd.execute();
            history.push(cmd);
        } else {
            System.out.println("Nút này chưa được gán lệnh!");
        }
    }

    public void pressUndo() {
        if (!history.isEmpty()) {
            Command lastCommand = history.pop();
            lastCommand.undo();
        } else {
            System.out.println("Không có lệnh nào để Undo.");
        }
    }
}