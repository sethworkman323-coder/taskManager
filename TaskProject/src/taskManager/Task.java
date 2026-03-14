/**
 * 
 */
package taskManager;

/**
 * 
 */
public class Task {
private String title;
private String desc;
private int prior;
private int due;
private Boolean complete;
public Task(String title, String desc, int prior, int due) {
	this.title = title;
	this.desc = desc;
	this.prior = prior;
	this.due = due;
	this.complete = false;
}
public String getTitle() {
	return title;
}
public String getDesc() {
	return desc;
}
public int getPrior() {
	return prior;
}
public int getDue() {
	return due;
}
public boolean markComplete() {
	complete = true;
	return complete;
}
@Override
	public String toString() {
		// TODO Auto-generated method stub
		return title + " | Priority: " + prior + " | Due: "+ due + " | Complete:" + complete;
	}


	/**
	 * @param args
	 */

}
