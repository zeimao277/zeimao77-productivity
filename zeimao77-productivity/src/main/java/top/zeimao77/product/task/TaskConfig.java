package top.zeimao77.product.task;

public class TaskConfig<C> {

    private String taskId;
    private String taskName;
    private C config;

    public TaskConfig(String taskId, String taskName) {
        this.taskId = taskId;
        this.taskName = taskName;
    }

    public TaskConfig(String taskId, String taskName, C config) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.config = config;
    }

    public String getTaskId() {
        return taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public C getConfig() {
        return config;
    }

    public void setConfig(C config) {
        this.config = config;
    }
}
