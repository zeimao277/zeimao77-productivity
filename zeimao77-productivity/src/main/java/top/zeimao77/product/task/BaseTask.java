package top.zeimao77.product.task;

public abstract class BaseTask implements Runnable {
    protected volatile int status = 0;
    protected volatile boolean isRunning = false;
    protected TaskConfig taskConfig;

    public BaseTask(TaskConfig config) {
        this.taskConfig = config;
    }

    public void start() {

    }

    public void stop() {

    }

    public void monitor() {

    }

    @Override
    public void run() {
        while (isRunning) {
            doRun();
        }
    }

    public abstract void doRun();

    public int getStatus() {
        return status;
    }
}
