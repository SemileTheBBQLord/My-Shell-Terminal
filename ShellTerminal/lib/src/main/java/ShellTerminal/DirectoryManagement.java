package ShellTerminal;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedList;
import java.util.List;
//for getting and changing directories
public class DirectoryManagement {
	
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
	/*
	void setDirectory(String input) {
		this.newDirectory = directory;
		Path newPath = Paths.get(newDirectory.getPath());
		Path s = newPath.resolve(input).toAbsolutePath().normalize();
		this.newDirectory = s.toFile();
		
		if (directory.isDirectory()) {
			this.directory = newDirectory;
		}
		else {
			System.out.println(newDirectory + ": No such file or directory");
		}
	}
	*/	
}
