package ShellTerminal;
import java.io.File;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Start {
	static ShellScreen s = new ShellScreen();
	private String filePath;
	private String[] paths;
	private File directory;
	private List<String> listofCurrentPath = new LinkedList<String>();
	
	void setDefaultPath() {
		directory = new File(" ");
		filePath = System.getenv("PATH");
		paths = filePath.split(":");
	}
	
	void setEachPathinList() {
		for (int j = 0; j < paths.length;j++) {
			listofCurrentPath.add(paths[j]);
		}
	}
	List<String> getListofCurrentPath() {
		return listofCurrentPath;
	}
	void setListofCurrentPath(List<String> listofCurrentPath) {
		this.listofCurrentPath = listofCurrentPath;
	}
	File getDirectory() {
		return directory;
	}
	String getPath() {
		return filePath;
	}
	public static void main(String[] args) {
		Start con = new Start();
		con.setDefaultPath();
		con.setEachPathinList();
		System.out.println("Running Shell");
	
		ShellScreen s = new ShellScreen(800,600,"Shell Terminal");
		
    }
	void returnResultToPrompt(String result) {
		s.enterResult(result);
	}
	void addLineCounter() {
		s.addNumberLineCounter();
		s.addlineTerminalField();
	}
}