package State;

public class NewState extends ThreadState {
    public NewState() {
        state = StateSet.NEW;
        System.out.println("新建线程");
    }

    @Override
    public void start(ThreadContext tc) {
        System.out.println("调用了Start方法");
        if (state == StateSet.NEW) {
            // 切换到可运行状态
            tc.setThreadState(new RunnableState());
        } else {
            System.out.println("当前线程不是新建状态");
        }
    }

    @Override
    public void run(ThreadContext tc) {
        System.out.println("新建状态下不能直接运行！");
    }
}
