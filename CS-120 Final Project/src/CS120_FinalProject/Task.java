package CS120_FinalProject;

public class Task {

    private String taskName;

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    private String description;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    private String deadLine;
    public String getDeadLine() {
        return deadLine;
    }

    public void setDeadLine(String deadLine) {
        this.deadLine = deadLine;
    }

    private int priority;

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public Task(String taskName, String description, String deadLine,
                int priority) {

        this.taskName = taskName;
        this.description = description;
        this.deadLine = deadLine;
        this.priority = priority;
    }

    public String toString() {
        return "Task name: " + getTaskName() + "\nTask description: " + getDescription() + "\nDeadline: " +
                getDeadLine() + "\nPriority: " + getPriority();
    }
}
