package State;

public class RunnableState extends ThreadState {
    public RunnableState() {
        state = StateSet.RUNNABLE;
        System.out.println("线程进入可运行状态");
    }

    @Override
    public void start(ThreadContext tc) {
        System.out.println("线程已经启动，无需重复调用start()");
    }

    @Override
    public void run(ThreadContext tc) {
        System.out.println("线程正在运行...");
        // 运行结束，切换到终止状态
        tc.setThreadState(new TerminatedState());
    }
}
