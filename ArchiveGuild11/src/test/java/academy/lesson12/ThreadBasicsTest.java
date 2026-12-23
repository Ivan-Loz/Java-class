package academy.lesson12;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ThreadBasicsTest {
    private static class NameRecorder implements Runnable {
        private String executedIn;

        @Override
        public void run() {
            executedIn = Thread.currentThread().getName();
        }

        String getExecutedIn() {
            return executedIn;
        }
    }

    @Test
    void callingRunDirectlyDoesNotStartANewThread() {
        NameRecorder task = new NameRecorder();
        String testThread = Thread.currentThread().getName();
        task.run();
        assertEquals(testThread, task.getExecutedIn());
    }

    @Test
    void startRunsTaskInNamedThreadAndJoinWaits() throws InterruptedException {
        NameRecorder task = new NameRecorder();
        Thread worker = new Thread(task, "demo-knight");
        worker.start();
        worker.join();
        assertEquals("demo-knight", task.getExecutedIn());
        assertFalse(worker.isAlive());
    }

    @Test
    void oneThreadCannotBeStartedTwice() throws InterruptedException {
        Thread worker = new Thread(() -> { }, "demo-once");
        worker.start();
        worker.join();
        assertThrows(IllegalThreadStateException.class, worker::start);
    }
}
