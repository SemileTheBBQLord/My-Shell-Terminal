package ShellTerminal;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.LinkedList;
import java.util.List;

public class commands {
	private List<String> RestofPrompts;
	private String id = "||";
	private Start shellPath = new Start();
	DirectoryManagement directory = new DirectoryManagement();
	void setlistofprompts(List<String> inputtedPrompt) {
		RestofPrompts = inputtedPrompt;
	}
	
	void start(String input) throws IOException {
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
			break;
		case "pwd":
			pwdCommand();
			break;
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
					case "pwd":
						shellPath.returnResultToPrompt("pwd is a built-in command");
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
		File exe = new File(fileToBeFound);
		String[] currentPath = shellPath.getPathDirectory();
		String fullPath = shellPath.getfullPath();
		File fileToBeExecuted;
		for (String o : currentPath) {
			fileToBeExecuted = new File(o + "\\\\" + exe);
			if (fileToBeExecuted.exists() && fileToBeExecuted.canExecute()) {
				shellPath.returnResultToPrompt(fileToBeFound + " exists as a Path.");
			}
		}
		
		fileToBeExecuted = new File(fullPath + "\\\\" + exe);
		if (fileToBeExecuted.exists() && fileToBeExecuted.canExecute() == true) {
			shellPath.returnResultToPrompt(fileToBeFound + " exists and executable in current directory.");
		}
		else {
			shellPath.returnResultToPrompt(fileToBeFound + " : not found");
		}
		
	}
	void cdCommand() throws IOException {
		int intas = 0;
		shellPath.addLineCounter();
		while (intas < RestofPrompts.size()) {
			if (RestofPrompts.get(intas).contentEquals(id)) {
				RestofPrompts.remove(intas);
				break;
			}
			else {
				shellPath.changeDirectory(RestofPrompts.get(intas));
				RestofPrompts.remove(intas);
			}
		}
		
		shellPath.returnResultToPrompt("\n");
	}
	void pwdCommand() {
		shellPath.addLineCounter();
		
		Path currentPath = shellPath.getDirectory(); 
		String path = currentPath.toString();
		
		shellPath.returnResultToPrompt(path);
		shellPath.returnResultToPrompt("\n");
	}
}