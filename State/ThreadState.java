package State;

public abstract class ThreadState {
    protected StateSet state;

    public abstract void start(ThreadContext tc);
    public abstract void run(ThreadContext tc);
}