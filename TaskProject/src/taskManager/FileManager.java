/**
 * 
 */
package taskManager;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

/**
 * 
 */
public class FileManager {
private String filename = "tasks.txt";
public void saveTasks(TaskManager manager) {
	try {
		FileWriter file = new FileWriter(filename);
		BufferedWriter fileBuffer = new BufferedWriter(file);
		for (Task t : manager.getTasks()) {
			fileBuffer.write(t.toString());
			fileBuffer.newLine();
			
		}
		fileBuffer.close();
		
	} catch(IOException e) {
		System.out.println("Error: cannot write to file");
	}
	
}
public void loadTasks(TaskManager manager) {
	try {
		FileReader file = new FileReader(filename);
		BufferedReader readerBuffer = new BufferedReader(file);
		String line;
		while((line = readerBuffer.readLine())!= null) {
			System.out.println(line);
		}
		readerBuffer.close();
	}catch(IOException e) {
		System.out.println("Error: cannot write this to file");
	}
}
}
