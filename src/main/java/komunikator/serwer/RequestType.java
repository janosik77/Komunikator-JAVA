package komunikator.serwer;

abstract public class RequestType {
    private int taskId;


    public int getTaskId() {
        return taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }
}
