package state;

import enums.TaskStatus;
import model.Task;

public class DoneState extends TaskState {
    @Override
    public TaskStatus getStatus(){
        return TaskStatus.DONE;
    }

    // reopen
    @Override
    public TaskState moveToTodo(Task task){
        return new TodoState();
    }
}
