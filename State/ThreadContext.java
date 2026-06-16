package State;

public class ThreadContext {
    private ThreadState state;


    public ThreadContext() {
        this.state = new NewState();
    }

    public void setThreadState(ThreadState state) {
        this.state = state;
    }


    public void start() {
        state.start(this);
    }

    public void run() {
        state.run(this);
    }
}