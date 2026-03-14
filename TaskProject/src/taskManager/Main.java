/**
 * 
 */
package taskManager;
import java.util.Scanner;
/**
 * 
 */
public class Main {
/**
	 * @param args
	 */
	public static void main(String[] args) {
		boolean bool = true;
		TaskManager manager = new TaskManager();
		FileManager fileMan = new FileManager();
		fileMan.loadTasks(manager);
;		Scanner input = new Scanner(System.in);
		// TODO Auto-generated method stub
		while( bool) {
			System.out.println("1. Create Task ");
			System.out.println("2. View Tasks ");
			System.out.println("3. Mark Task Complete ");
			System.out.println("4. Delete Task ");
			System.out.println("5. Save Tasks");
			System.out.println("6. Exit");
			System.out.println();
			System.out.println("Select option: ");
			
			
			int answer = input.nextInt();
			input.nextLine();
			if (answer == 1) {
				System.out.println("Enter title: ");
				String title = input.nextLine();
				input.nextLine();
				System.out.println("Enter description: ");
				String desc = input.nextLine();
				input.nextLine();
				System.out.println("Enter priority: ");
				int prior = input.nextInt();
				input.nextLine();
				System.out.println("Enter due Date ");
				int due = input.nextInt();
				input.nextLine();
				Task task = new Task(title, desc, prior, due);
				manager.addTask(task);
				
			} else if (answer == 2) {
				manager.listTasks();
			}else if (answer == 3) {
				System.out.println("Which Task: ");
				int taskNum = input.nextInt();
				manager.markTaskComplete(taskNum);
			}else if (answer == 4) {
				System.out.println("Which Task: ");
				int taskNum = input.nextInt();
				manager.removeTask(taskNum);
			}else if (answer == 5) {
				fileMan.saveTasks(manager);
			}else if (answer == 6) {
				bool = false;
				System.out.println("Successfully Exited");
			}else {
				System.out.println("Command not recognized");
			}
			System.out.println(answer);
		}
	}

}
