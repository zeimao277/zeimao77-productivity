package top.zeimao77.product.task;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;

public class TaskManager {

    private static Logger logger = LoggerFactory.getLogger(TaskManager.class);

    private final HashMap<String,BaseTask> taskMap = new HashMap<>();
    public void start() {
        taskMap.values().forEach(BaseTask::start);
    }

    public void stop() {
        taskMap.values().forEach(BaseTask::stop);
    }

    public void monitor() {
        taskMap.forEach((k,v) -> {
            logger.info("task(id={}),status:｛｝",k,v.getStatus());
            v.monitor();
        });
    }


}
