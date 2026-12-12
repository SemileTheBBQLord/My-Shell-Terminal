package ShellTerminal;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedList;
import java.util.List;
//for getting and changing directories
public class DirectoryManagement {
	static Path path;
	static String filePath;
	static String[] pathsArray;
	static File directory;
	static List<String> listofCurrentPath = new LinkedList<String>();
	
	List<String> getListofCurrentPath() {
		return listofCurrentPath;
	}
	Path getDirectory() {
		return path;
	}
	String[] getPath() {
		return pathsArray;
	}

	String getFullPath() {
		return filePath;
	}

	void setNewPath(Path newPath) {
		path = newPath;
		filePath = path.toString();
		pathsArray = filePath.split("\\\\");
	}

	void defaultSetup() {
		path = Paths.get("").toAbsolutePath();
		filePath = path.toString();
		pathsArray = filePath.split("\\\\");
		
		
	}	
}
