package com.android.systemui.util.kotlin.dispatchers;

import java.io.Closeable;
import java.lang.invoke.VarHandle;
import java.util.AbstractQueue;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SynchronizedLinkedBlockingQueue extends AbstractQueue implements BlockingQueue, Closeable {
    private final AtomicInteger count;
    private Node head;
    private final AtomicBoolean notificationPending;
    public final ExecutorService notifierExecutor;
    private final Object putLock;
    private final Runnable signalConsumersRunnable;
    private Node tail;
    private final Object takeLock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Node {
        private Node next;
        private Runnable task;

        public Node(Runnable runnable, Node node) {
            this.task = runnable;
            this.next = node;
        }

        public final Node getNext() {
            return this.next;
        }

        public final Runnable getTask() {
            return this.task;
        }

        public final void setNext(Node node) {
            this.next = node;
        }

        public final void setTask(Runnable runnable) {
            this.task = runnable;
        }
    }

    public SynchronizedLinkedBlockingQueue() {
        Node node = new Node(null, null);
        this.head = node;
        this.tail = node;
        this.count = new AtomicInteger(0);
        this.putLock = new Object();
        this.takeLock = new Object();
        this.notifierExecutor = Executors.newSingleThreadExecutor(SynchronizedLinkedBlockingQueue$notifierExecutor$1.INSTANCE);
        this.notificationPending = new AtomicBoolean(false);
        SynchronizedLinkedBlockingQueue$signalConsumersRunnable$1 synchronizedLinkedBlockingQueue$signalConsumersRunnable$1 = new SynchronizedLinkedBlockingQueue$signalConsumersRunnable$1();
        synchronizedLinkedBlockingQueue$signalConsumersRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.signalConsumersRunnable = synchronizedLinkedBlockingQueue$signalConsumersRunnable$1;
    }

    private static /* synthetic */ void getHead$annotations() {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.notifierExecutor.shutdown();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingQueue
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof Runnable) {
            return super.contains((Runnable) obj);
        }
        return false;
    }

    public final Runnable dequeue() {
        Node next = this.head.getNext();
        next.getClass();
        Runnable task = next.getTask();
        task.getClass();
        next.setTask(null);
        this.head = next;
        return task;
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super Runnable> collection) {
        throw new UnsupportedOperationException("drainTo() not supported by SynchronizedLinkedBlockingQueue");
    }

    public int getSize() {
        return this.count.get();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<Runnable> iterator() {
        throw new UnsupportedOperationException("iterator() not supported by SynchronizedLinkedBlockingQueue");
    }

    @Override // java.util.Queue, java.util.concurrent.BlockingQueue
    public boolean offer(Runnable runnable) {
        Node node = new Node(runnable, null);
        synchronized (this.putLock) {
            this.tail.setNext(node);
            this.tail = node;
            this.count.getAndIncrement();
        }
        if (this.notificationPending.compareAndSet(false, true)) {
            this.notifierExecutor.execute(this.signalConsumersRunnable);
        }
        return true;
    }

    @Override // java.util.Queue
    public Runnable peek() {
        if (this.count.get() == 0) {
            return null;
        }
        synchronized (this.takeLock) {
            if (this.count.get() == 0) {
                return null;
            }
            Node next = this.head.getNext();
            return next != null ? next.getTask() : null;
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public Runnable poll(long j, TimeUnit timeUnit) throws InterruptedException {
        long nanos = timeUnit.toNanos(j);
        long jNanoTime = System.nanoTime() + nanos;
        try {
            synchronized (this.takeLock) {
                while (this.count.get() == 0) {
                    try {
                        if (nanos <= 0) {
                            return null;
                        }
                        this.takeLock.wait(nanos / 1000000, (int) (nanos % 1000000));
                        nanos = jNanoTime - System.nanoTime();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Runnable runnableDequeue = dequeue();
                this.count.decrementAndGet();
                return runnableDequeue;
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw e;
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public final int remainingCapacity() {
        return Integer.MAX_VALUE;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.concurrent.BlockingQueue
    public final /* bridge */ boolean remove(Object obj) {
        if (obj == null ? true : obj instanceof Runnable) {
            return super.remove((Runnable) obj);
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.concurrent.BlockingQueue
    public Runnable take() throws InterruptedException {
        Runnable runnableDequeue;
        try {
            synchronized (this.takeLock) {
                while (this.count.get() == 0) {
                    try {
                        this.takeLock.wait();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                runnableDequeue = dequeue();
                if (this.count.decrementAndGet() > 0) {
                    this.takeLock.notify();
                }
            }
            return runnableDequeue;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw e;
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public void put(Runnable runnable) {
        offer(runnable);
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super Runnable> collection, int i) {
        throw new UnsupportedOperationException("drainTo() not supported by SynchronizedLinkedBlockingQueue");
    }

    @Override // java.util.concurrent.BlockingQueue
    public boolean offer(Runnable runnable, long j, TimeUnit timeUnit) {
        return offer(runnable);
    }

    @Override // java.util.Queue
    public Runnable poll() {
        Runnable runnableDequeue = null;
        if (this.count.get() == 0) {
            return null;
        }
        synchronized (this.takeLock) {
            if (this.count.get() > 0) {
                runnableDequeue = dequeue();
                this.count.decrementAndGet();
            }
        }
        return runnableDequeue;
    }
}
