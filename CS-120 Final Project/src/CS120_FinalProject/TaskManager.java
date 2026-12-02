package CS120_FinalProject;

import java.util.ArrayList;

public class TaskManager {

    private ArrayList<Task> tasks = new ArrayList<>();

    private String addTask (Task task) {
        if (!tasks.contains(task)) {
            tasks.add(task);
            return "Task added!";
        } else {
            return "Task already in list.";
        }
    }

    private String deleteTask (Task task) {
        if (tasks.contains(task)) {
            tasks.remove(task);
            return "Task deleted!";
        } else {
            return "Task not in list.";
        }
    }

    private String editTask(Task task) {
        if (tasks.contains(task)) {
            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i) == task) {
                    tasks.set(i, task);
                    return "Task edited successfully!";
                }
            }
        } else {
            return "Task is not in list.";
        }
        return "";
    }
}
