package ShellTerminal;

import java.io.File;
import java.util.LinkedList;
import java.util.List;

public class commands {
	private List<String> RestofPrompts;
	private String id = "||";
	private Start shellPath = new Start();
	void setlistofprompts(List<String> inputtedPrompt) {
		RestofPrompts = inputtedPrompt;
	}
	
	void start(String input) {
		switch (input) {
		case "echo":
			echoCommand();
			break;
		case "type":
			typeCommand();
			break;
		case "exit":
			exitConsole();
		case "cd":
			cdCommand();
		case "pwd":
			pwdCommand();
		default:
			break;
		}
	}
	void echoCommand() {
		shellPath.addLineCounter();
		int intas = 0;
			while (intas < RestofPrompts.size()) {
				if (RestofPrompts.get(intas).contentEquals(id)) {
					RestofPrompts.remove(intas);
					break;
				}
				else {
					shellPath.returnResultToPrompt(RestofPrompts.get(intas) + " ");
					RestofPrompts.remove(intas);
				}
			}
			shellPath.returnResultToPrompt("\n");
			
	}
	void typeCommand() {
		int typePos = 0;
		shellPath.addLineCounter();
			while (typePos < RestofPrompts.size()) {
				String in = RestofPrompts.get(typePos);
				if (in.contentEquals(id)) {
					RestofPrompts.remove(typePos);
					break;
				}
				else {
					switch (in) {
					case "echo":
						shellPath.returnResultToPrompt("Echo is a built-in command");
						RestofPrompts.remove(typePos);
						continue;
					case "type":
						shellPath.returnResultToPrompt("Type is a built-in command");
						RestofPrompts.remove(typePos);
						continue;
					case "exit":
						shellPath.returnResultToPrompt("Exit is a built-in command");
						RestofPrompts.remove(typePos);
						continue;
					case "cd":
						shellPath.returnResultToPrompt("cd is a built-in command");
						RestofPrompts.remove(typePos);
						continue;
					default:
						isLocatableAndExecutableFile(in);
						RestofPrompts.remove(typePos);
						continue;	
						
					}
				}
			}
			shellPath.returnResultToPrompt("\n");
			
	}
	void exitConsole() {
		clearList();
		System.exit(1);
	}
	void clearList() {
		RestofPrompts.clear();
	}
	void isLocatableAndExecutableFile(String fileToBeFound){
		List<String> p = new LinkedList<String>();
		p = shellPath.getListofCurrentPath();
		boolean foundFile = false;
		
		for (int i = 0; i < p.size();i++) {
			String part = p.get(i);
			if (new File(part + "/" + fileToBeFound).exists() && new File(part + "/" + fileToBeFound).canExecute()) {
				System.out.println(fileToBeFound + " is " + part + "/" + fileToBeFound);
		        foundFile = true;
		        break;
			}
			
		}
		if (!foundFile) {
			System.out.println(fileToBeFound + ": not found");
		}
		
	}
	void cdCommand() {
		int intas = 0;
		while (intas < RestofPrompts.size()) {
			if (RestofPrompts.get(intas).contentEquals(id)) {
				RestofPrompts.remove(intas);
				break;
			}
			else {
				//shellPath.setDirectory(RestofPrompts.get(intas));
				RestofPrompts.remove(intas);
			}
		}
		System.out.println();
		
	}
	void pwdCommand() {
		String currentPath = shellPath.getPath(); 
		System.out.println(currentPath);
	}
}
