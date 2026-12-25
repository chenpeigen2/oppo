package androidx.arch.core.executor;

import androidx.arch.core.executor.DefaultTaskExecutor;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ArchTaskExecutor extends TaskExecutor {
    public static final ArchTaskExecutor$$ExternalSyntheticLambda0 sIOThreadExecutor;
    public static volatile ArchTaskExecutor sInstance;
    public static final ArchTaskExecutor$$ExternalSyntheticLambda0 sMainThreadExecutor;
    public final DefaultTaskExecutor mDefaultTaskExecutor;
    public TaskExecutor mDelegate;

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.arch.core.executor.ArchTaskExecutor$$ExternalSyntheticLambda0] */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.arch.core.executor.ArchTaskExecutor$$ExternalSyntheticLambda0] */
    static {
        final int i = 0;
        sMainThreadExecutor = new Executor() { // from class: androidx.arch.core.executor.ArchTaskExecutor$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                switch (i) {
                    case 0:
                        ArchTaskExecutor.getInstance().postToMainThread(runnable);
                        break;
                    default:
                        ArchTaskExecutor.getInstance().executeOnDiskIO(runnable);
                        break;
                }
            }
        };
        final int i2 = 1;
        sIOThreadExecutor = new Executor() { // from class: androidx.arch.core.executor.ArchTaskExecutor$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                switch (i2) {
                    case 0:
                        ArchTaskExecutor.getInstance().postToMainThread(runnable);
                        break;
                    default:
                        ArchTaskExecutor.getInstance().executeOnDiskIO(runnable);
                        break;
                }
            }
        };
    }

    public ArchTaskExecutor() {
        DefaultTaskExecutor defaultTaskExecutor = new DefaultTaskExecutor();
        defaultTaskExecutor.mLock = new Object();
        DefaultTaskExecutor.AnonymousClass1 anonymousClass1 = new DefaultTaskExecutor.AnonymousClass1();
        anonymousClass1.mThreadId = new AtomicInteger(0);
        VarHandle.storeStoreFence();
        defaultTaskExecutor.mDiskIO = Executors.newFixedThreadPool(4, anonymousClass1);
        VarHandle.storeStoreFence();
        this.mDefaultTaskExecutor = defaultTaskExecutor;
        this.mDelegate = defaultTaskExecutor;
    }

    public static Executor getIOThreadExecutor() {
        return sIOThreadExecutor;
    }

    public static ArchTaskExecutor getInstance() {
        if (sInstance != null) {
            return sInstance;
        }
        synchronized (ArchTaskExecutor.class) {
            try {
                if (sInstance == null) {
                    sInstance = new ArchTaskExecutor();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sInstance;
    }

    public static Executor getMainThreadExecutor() {
        return sMainThreadExecutor;
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    public final void executeOnDiskIO(Runnable runnable) {
        this.mDelegate.executeOnDiskIO(runnable);
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    public final boolean isMainThread() {
        return this.mDelegate.isMainThread();
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    public final void postToMainThread(Runnable runnable) {
        this.mDelegate.postToMainThread(runnable);
    }

    public void setDelegate(TaskExecutor taskExecutor) {
        if (taskExecutor == null) {
            taskExecutor = this.mDefaultTaskExecutor;
        }
        this.mDelegate = taskExecutor;
    }
}
