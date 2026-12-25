package com.oplus.ovoiceskillservice.utils;

import android.util.Log;
import com.oplus.ovoiceskillservice.utils.ThreadTask;
import java.util.LinkedList;
import java.util.Queue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ThreadTaskPool {
    private static final String TAG = "OVSS.ThreadTaskPool";
    private static final long TIMEOUT_INFINITE = 0;
    private static Thread executorThread;
    private static Queue<ThreadTask> tasks = new LinkedList();
    private static RunState running = RunState.RUNNING;
    private static long stopTimeout = 0;
    private static long stopRecordTime = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.ovoiceskillservice.utils.ThreadTaskPool$2, reason: invalid class name */
    /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$oplus$ovoiceskillservice$utils$ThreadTask$TaskGuard;

        static {
            int[] iArr = new int[ThreadTask.TaskGuard.values().length];
            $SwitchMap$com$oplus$ovoiceskillservice$utils$ThreadTask$TaskGuard = iArr;
            try {
                iArr[ThreadTask.TaskGuard.ENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$oplus$ovoiceskillservice$utils$ThreadTask$TaskGuard[ThreadTask.TaskGuard.DISCARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$oplus$ovoiceskillservice$utils$ThreadTask$TaskGuard[ThreadTask.TaskGuard.RETRY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum RunState {
        RUNNING,
        STOP_TASKOVER,
        STOP_NOW
    }

    public static void add(ThreadTask threadTask) {
        Thread thread = executorThread;
        if (thread == null) {
            start();
        } else if (!thread.isAlive() || executorThread.isInterrupted()) {
            Log.d(TAG, "executorThread is not alive");
            try {
                executorThread.interrupt();
                start();
            } catch (Exception e) {
                Log.e(TAG, "executorThread.start error", e);
            }
        }
        tasks.offer(threadTask);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void doRun() throws InterruptedException {
        RunState runState;
        RunState runState2;
        Log.d(TAG, "taskThread run start");
        long j = 0;
        while (true) {
            if (!running.equals(RunState.STOP_NOW)) {
                if (j < 300) {
                    try {
                        ThreadTask threadTaskPoll = tasks.poll();
                        if (threadTaskPoll != null) {
                            try {
                                int i = AnonymousClass2.$SwitchMap$com$oplus$ovoiceskillservice$utils$ThreadTask$TaskGuard[threadTaskPoll.guard().ordinal()];
                                if (i == 1) {
                                    Log.d(TAG, "task enter");
                                    threadTaskPoll.run();
                                } else if (i == 2) {
                                    Log.d(TAG, "task discard");
                                } else if (i == 3) {
                                    tasks.offer(threadTaskPoll);
                                }
                                j = 0;
                            } catch (InterruptedException e) {
                                e = e;
                                j = 0;
                                Log.e(TAG, "sleep interrupted", e);
                            }
                        }
                        runState = running;
                        runState2 = RunState.STOP_TASKOVER;
                    } catch (InterruptedException e2) {
                        e = e2;
                    }
                    if (!runState.equals(runState2) || tasks.size() != 0) {
                        if (running.equals(runState2) && System.currentTimeMillis() - stopRecordTime >= stopTimeout) {
                            Log.d(TAG, "stop timeout");
                            terminate();
                            break;
                        } else if (tasks.size() <= 1) {
                            Thread.sleep(100L);
                            j++;
                        }
                    } else {
                        Log.d(TAG, "stop task over");
                        terminate();
                        break;
                    }
                } else {
                    return;
                }
            } else {
                break;
            }
        }
        Log.d(TAG, "taskThread run over!!!");
    }

    public static void shutdown(long j) throws InterruptedException {
        Log.d(TAG, "shutdown: " + j);
        stopTimeout = j;
        stopRecordTime = System.currentTimeMillis();
        running = RunState.STOP_TASKOVER;
        try {
            Thread thread = executorThread;
            if (thread != null) {
                thread.join(j);
            }
        } catch (InterruptedException e) {
            Log.e(TAG, "join interrupted", e);
        }
    }

    public static void shutdownAndWait(long j, Object obj) throws InterruptedException {
        shutdown(j);
    }

    public static void start() {
        running = RunState.RUNNING;
        stopTimeout = 0L;
        stopRecordTime = 0L;
        Thread thread = new Thread(new Runnable() { // from class: com.oplus.ovoiceskillservice.utils.ThreadTaskPool.1
            @Override // java.lang.Runnable
            public void run() throws InterruptedException {
                ThreadTaskPool.doRun();
            }
        });
        executorThread = thread;
        thread.start();
    }

    public static void terminate() {
        Log.d(TAG, "terminate");
        running = RunState.STOP_NOW;
        tasks.clear();
    }

    public static void shutdown() throws InterruptedException {
        Log.d(TAG, "shutdown");
        shutdown(0L);
    }
}
