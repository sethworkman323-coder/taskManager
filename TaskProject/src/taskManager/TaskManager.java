/**
 * 
 */
package taskManager;

import java.util.ArrayList;

/**
 * 
 */
public class TaskManager {
ArrayList<Task> tasks;
public TaskManager(){
	tasks = new ArrayList<>();
}
public ArrayList<Task> getTasks(){
	return tasks;
}
public void addTask(Task task) {
	tasks.add(task);
}
public void removeTask(int num) {
	tasks.remove(num);
}
public void listTasks() {
	if (tasks.isEmpty()){
		System.out.println("No tasks available");
		return;
	}
	for (int i=0; i <tasks.size(); i++) {
		System.out.println(i + ": " + tasks.get(i));
	}
}
public void markTaskComplete(int num) {
	tasks.get(num).markComplete();
	
}
}
