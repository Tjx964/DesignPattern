package State;

public class TerminatedState extends ThreadState {
    public TerminatedState() {
        state = StateSet.TERMINATED;
        System.out.println("线程已终止");
    }

    @Override
    public void start(ThreadContext tc) {
        System.out.println("线程已终止，无法重新启动！");
    }

    @Override
    public void run(ThreadContext tc) {
        System.out.println("线程已终止，无法再次运行！");
    }
}
