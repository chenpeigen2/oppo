package io.grpc.internal;

import com.google.common.base.Preconditions;
import io.grpc.internal.GrpcUtil;
import java.lang.invoke.VarHandle;
import java.util.IdentityHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SharedResourceHolder {
    public static final SharedResourceHolder holder;
    public ScheduledExecutorService destroyer;
    public AnonymousClass1 destroyerFactory;
    public IdentityHashMap instances;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: io.grpc.internal.SharedResourceHolder$1, reason: invalid class name */
    public final class AnonymousClass1 {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: io.grpc.internal.SharedResourceHolder$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ SharedResourceHolder this$0;
        public /* synthetic */ Instance val$cached;
        public /* synthetic */ Object val$instance;
        public /* synthetic */ GrpcUtil.AnonymousClass3 val$resource;

        /* JADX WARN: Finally extract failed */
        @Override // java.lang.Runnable
        public final void run() {
            synchronized (this.this$0) {
                try {
                    if (this.val$cached.refcount == 0) {
                        try {
                            GrpcUtil.AnonymousClass3 anonymousClass3 = this.val$resource;
                            Object obj = this.val$instance;
                            switch (anonymousClass3.$r8$classId) {
                                case 0:
                                    ((ExecutorService) ((Executor) obj)).shutdown();
                                    break;
                                default:
                                    ((ScheduledExecutorService) obj).shutdown();
                                    break;
                            }
                            this.this$0.instances.remove(this.val$resource);
                            if (this.this$0.instances.isEmpty()) {
                                this.this$0.destroyer.shutdown();
                                this.this$0.destroyer = null;
                            }
                        } catch (Throwable th) {
                            this.this$0.instances.remove(this.val$resource);
                            if (this.this$0.instances.isEmpty()) {
                                this.this$0.destroyer.shutdown();
                                this.this$0.destroyer = null;
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Instance {
        public ScheduledFuture destroyTask;
        public Object payload;
        public int refcount;
    }

    static {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        SharedResourceHolder sharedResourceHolder = new SharedResourceHolder();
        sharedResourceHolder.instances = new IdentityHashMap();
        sharedResourceHolder.destroyerFactory = anonymousClass1;
        VarHandle.storeStoreFence();
        holder = sharedResourceHolder;
    }

    public static Object get(GrpcUtil.AnonymousClass3 anonymousClass3) {
        Object obj;
        SharedResourceHolder sharedResourceHolder = holder;
        synchronized (sharedResourceHolder) {
            try {
                Instance instance = (Instance) sharedResourceHolder.instances.get(anonymousClass3);
                if (instance == null) {
                    Object objCreate = anonymousClass3.create();
                    instance = new Instance();
                    instance.payload = objCreate;
                    VarHandle.storeStoreFence();
                    sharedResourceHolder.instances.put(anonymousClass3, instance);
                }
                ScheduledFuture scheduledFuture = instance.destroyTask;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                    instance.destroyTask = null;
                }
                instance.refcount++;
                obj = instance.payload;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public static void release(GrpcUtil.AnonymousClass3 anonymousClass3, Object obj) {
        SharedResourceHolder sharedResourceHolder = holder;
        synchronized (sharedResourceHolder) {
            try {
                Instance instance = (Instance) sharedResourceHolder.instances.get(anonymousClass3);
                if (instance == null) {
                    throw new IllegalArgumentException("No cached instance found for " + anonymousClass3);
                }
                Preconditions.checkArgument(obj == instance.payload, "Releasing the wrong instance");
                Preconditions.checkState(instance.refcount > 0, "Refcount has already reached zero");
                int i = instance.refcount - 1;
                instance.refcount = i;
                if (i == 0) {
                    Preconditions.checkState(instance.destroyTask == null, "Destroy task already scheduled");
                    if (sharedResourceHolder.destroyer == null) {
                        sharedResourceHolder.destroyerFactory.getClass();
                        sharedResourceHolder.destroyer = Executors.newSingleThreadScheduledExecutor(GrpcUtil.getThreadFactory("grpc-shared-destroyer-%d"));
                    }
                    ScheduledExecutorService scheduledExecutorService = sharedResourceHolder.destroyer;
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                    anonymousClass2.this$0 = sharedResourceHolder;
                    anonymousClass2.val$cached = instance;
                    anonymousClass2.val$resource = anonymousClass3;
                    anonymousClass2.val$instance = obj;
                    VarHandle.storeStoreFence();
                    LogExceptionRunnable logExceptionRunnable = new LogExceptionRunnable();
                    logExceptionRunnable.task = anonymousClass2;
                    VarHandle.storeStoreFence();
                    instance.destroyTask = scheduledExecutorService.schedule(logExceptionRunnable, 1L, TimeUnit.SECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
