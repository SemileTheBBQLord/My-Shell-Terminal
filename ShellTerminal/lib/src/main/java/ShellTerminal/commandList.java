package ShellTerminal;
import java.util.List;
import java.io.IOException;
import java.util.LinkedList;

public class commandList {
	private List<String> commandsToBePerformed = new LinkedList<String>();
	private List<String> prompts = new LinkedList<String>();
	private List<String> list = new LinkedList<String>();
	private String[] listOfCommands = {"echo", "type", "exit", "cd", "pwd"};

	void setcommand(String[] input) {
		for (int j = 0;j < input.length;j++) {
			list.add(input[j]);
		}
	}
	void start() throws IOException {
		String id = "||";
		for (int pos = 0;pos < list.size();pos++) {
			String check = list.get(pos);
			if(identify(check) && pos == 0) {
				addCommand(check);
			}
			else if(identify(check) && list.get(pos-1).contentEquals(id)) {
				addCommand(check);
			}
			else {
				addPrompt(check);
			}
		}
		performCommand();
	}
	boolean identify(String index) {
		for (int p = 0; p < listOfCommands.length;p++) {
			if (index.contentEquals(listOfCommands[p])) {
				return true;
			}
		}
		return false;
	}
	void addPrompt(String prompt) {
		prompts.add(prompt);
	}
	void addCommand(String command) {
		commandsToBePerformed.add(command);
	}
	void performCommand() throws IOException {
		commands take = new commands();
		take.setlistofprompts(prompts);
			for (int m = 0; m < commandsToBePerformed.size(); m++) {
				String code = commandsToBePerformed.get(m);
				take.start(code);
			}
		clearListandCommands();
	}
	void clearListandCommands() {
		list.clear();
		commandsToBePerformed.clear();
	}
}