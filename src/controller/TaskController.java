package controller;

import constants.Message;
import constants.TypeName;
import dto.TaskDTO;
import exception.SystemException;
import java.util.ArrayList;
import java.util.List;
import model.Task;
import view.TaskView;

/**
 *
 * @author Nguyen Van
 */
public class TaskController {

    private List<Task> listTask = new ArrayList<>();
    private TaskDTO inputData = new TaskDTO();
    private TaskView view = new TaskView();

    private int id = 0;

    //contructor khong tham so
    public TaskController() {
    }

    //setter, truyen du lieu tu dto sang controller
    public void setInputData(TaskDTO inputData) {
        this.inputData = inputData;
    }

    //ham lay id
    public int getIdToAdd() {
        int id = 1;
        if (!listTask.isEmpty()) {
            //new=last+1
            id = listTask.get(listTask.size() - 1).getId() + 1;
        }
        return id;
    }
    //ham add task

    public void addTask() {

        //lay du lieu tu dto
        TypeName type = TypeName.fromId(inputData.getTypeId());
        Task task = new Task(++id, inputData.getName(), type, inputData.getDate(), inputData.getPlanFrom(), inputData.getPlanTo(), inputData.getAssign(), inputData.getReviewer());
        //add vao list
        listTask.add(task);

    }

    //ham delete task
    public void deleteTask() throws SystemException {
        //lay task co id trung
        Task task = checkIdExist();
        // neu ko co thi thong bao
        if (task == null) {
            throw new SystemException(Message.MSG_MENU);//in message id not exist
        }
        //xoa
        listTask.remove(task);

    }

    // ham display task
    public void showTask() {
        StringBuilder body = new StringBuilder();
        for (Task t : listTask) {
            body.append(t.toString());
        }
        view.setHeader(String.format("%s %5s %10s %15s %15s %10s %10s", "ID", "Name", " TaskType", "Date", "Time", "Assignee", "Reviewer"));
        view.setBody(body.toString());
        view.displayTask();
    }

    //ham kiem tra id ton tai
    public Task checkIdExist() throws SystemException {
        Task task = null;
        for (Task t : listTask) {
            if (t.getId() == inputData.getId()) {
                task = t;
                break;
            }
        }
        return task;
    }

}
