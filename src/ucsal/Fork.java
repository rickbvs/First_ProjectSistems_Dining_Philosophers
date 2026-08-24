package ucsal;

import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.ThreadLocalRandom;

class Fork {
    private final ReentrantLock lock = new ReentrantLock();
    private final int id;

    public Fork(int id) {
        this.id = id;
    }

    public void acquire() throws InterruptedException {
        lock.lockInterruptibly(); // Permite interrupção durante a espera
    }

    public void release() {
        if (lock.isHeldByCurrentThread()) {
            lock.unlock();
        }
    }

    public boolean tryAcquire() {
        return lock.tryLock();
    }

    public int getId() {
        return id;
    }
}
