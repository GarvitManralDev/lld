package observer;

import model.Task;

public interface TaskObserver {
    void update(Task task, String event);
}
