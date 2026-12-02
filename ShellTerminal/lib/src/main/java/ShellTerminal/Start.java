package ShellTerminal;
import java.io.File;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Start {
	static ShellScreen s = new ShellScreen();
	static DirectoryManagement dir;
	
	public static void main(String[] args) {
		dir = new DirectoryManagement();
		System.out.println("Running Shell");
		dir.defaultSetup();
		ShellScreen s = new ShellScreen(800,600,"Shell Terminal");
		
    }
	void returnResultToPrompt(String result) {
		s.enterResult(result);
	}
	void addLineCounter() {
		s.addNumberLineCounter();
		s.addlineTerminalField();
	}
	Path getDirectory() {
		return dir.getDirectory();
	}
	String[] getPathDirectory() {
		return dir.getPath();
	}
	public void changeDirectory(String pathsInput) {
		Path currentPath = dir.getDirectory();
	    Path newPath = currentPath.resolve(pathsInput).toAbsolutePath().normalize();
	    File newDir = newPath.toFile();
	    
	     if (newDir.exists()) {
	    	 dir.setNewPath(newPath);
	    	 returnResultToPrompt(newDir + " Has been setted as current directory."); 
	     }
	     else {
		     returnResultToPrompt(newDir + ": no such file or directory."); 
	     }
	     
	}
	 String getfullPath() {
		 return dir.getFullPath();
	}
}