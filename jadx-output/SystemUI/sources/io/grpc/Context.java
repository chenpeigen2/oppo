package io.grpc;

import java.io.Closeable;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class Context {
    public static final Context ROOT;
    public static final Logger log = Logger.getLogger(Context.class.getName());
    public CancellableContext cancellableAncestor;
    public int generation;
    public PersistentHashArrayMappedTrie$Node keyValueEntries;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CancellableContext extends Context implements Closeable {
        public Throwable cancellationCause;
        public boolean cancelled;
        public Deadline deadline;
        public ArrayList listeners;
        public AnonymousClass1 parentListener;
        public ScheduledFuture pendingDeadline;
        public Context uncancellableSurrogate;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: io.grpc.Context$CancellableContext$1, reason: invalid class name */
        public final class AnonymousClass1 implements CancellationListener {
            public /* synthetic */ CancellableContext this$0;

            @Override // io.grpc.Context.CancellationListener
            public final void cancelled(CancellableContext cancellableContext) {
                this.this$0.cancel(cancellableContext.cancellationCause());
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: io.grpc.Context$CancellableContext$1CancelOnExpiration, reason: invalid class name */
        public final class C1CancelOnExpiration implements Runnable {
            public /* synthetic */ CancellableContext this$0;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    this.this$0.cancel(new TimeoutException("context timed out"));
                } catch (Throwable th) {
                    Context.log.log(Level.SEVERE, "Cancel threw an exception, which should not happen", th);
                }
            }
        }

        public final void addListenerInternal(ExecutableListener executableListener) {
            synchronized (this) {
                try {
                    if (isCancelled()) {
                        executableListener.deliver();
                    } else {
                        ArrayList arrayList = this.listeners;
                        if (arrayList == null) {
                            ArrayList arrayList2 = new ArrayList();
                            this.listeners = arrayList2;
                            arrayList2.add(executableListener);
                            CancellableContext cancellableContext = this.cancellableAncestor;
                            if (cancellableContext != null) {
                                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                                anonymousClass1.this$0 = this;
                                VarHandle.storeStoreFence();
                                this.parentListener = anonymousClass1;
                                cancellableContext.addListenerInternal(new ExecutableListener(DirectExecutor.INSTANCE, anonymousClass1, this));
                            }
                        } else {
                            arrayList.add(executableListener);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // io.grpc.Context
        public final Context attach() {
            return this.uncancellableSurrogate.attach();
        }

        public final void cancel(Throwable th) {
            int i;
            boolean z;
            ScheduledFuture scheduledFuture;
            synchronized (this) {
                try {
                    i = 0;
                    if (this.cancelled) {
                        z = false;
                        scheduledFuture = null;
                    } else {
                        z = true;
                        this.cancelled = true;
                        scheduledFuture = this.pendingDeadline;
                        if (scheduledFuture != null) {
                            this.pendingDeadline = null;
                        } else {
                            scheduledFuture = null;
                        }
                        this.cancellationCause = th;
                    }
                } finally {
                }
            }
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            if (z) {
                synchronized (this) {
                    try {
                        ArrayList arrayList = this.listeners;
                        if (arrayList == null) {
                            return;
                        }
                        AnonymousClass1 anonymousClass1 = this.parentListener;
                        this.parentListener = null;
                        this.listeners = null;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            ExecutableListener executableListener = (ExecutableListener) obj;
                            if (executableListener.context == this) {
                                executableListener.deliver();
                            }
                        }
                        int size2 = arrayList.size();
                        while (i < size2) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            ExecutableListener executableListener2 = (ExecutableListener) obj2;
                            if (executableListener2.context != this) {
                                executableListener2.deliver();
                            }
                        }
                        CancellableContext cancellableContext = this.cancellableAncestor;
                        if (cancellableContext != null) {
                            cancellableContext.removeListener(anonymousClass1);
                        }
                    } finally {
                    }
                }
            }
        }

        @Override // io.grpc.Context
        public final Throwable cancellationCause() {
            if (isCancelled()) {
                return this.cancellationCause;
            }
            return null;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            cancel(null);
        }

        @Override // io.grpc.Context
        public final void detach(Context context) {
            this.uncancellableSurrogate.detach(context);
        }

        @Override // io.grpc.Context
        public Deadline getDeadline() {
            return this.deadline;
        }

        @Override // io.grpc.Context
        public final boolean isCancelled() {
            synchronized (this) {
                try {
                    if (this.cancelled) {
                        return true;
                    }
                    if (!super.isCancelled()) {
                        return false;
                    }
                    cancel(super.cancellationCause());
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void removeListener(AnonymousClass1 anonymousClass1) {
            synchronized (this) {
                try {
                    ArrayList arrayList = this.listeners;
                    if (arrayList != null) {
                        int size = arrayList.size() - 1;
                        while (true) {
                            if (size < 0) {
                                break;
                            }
                            ExecutableListener executableListener = (ExecutableListener) this.listeners.get(size);
                            if (executableListener.listener == anonymousClass1 && executableListener.context == this) {
                                this.listeners.remove(size);
                                break;
                            }
                            size--;
                        }
                        if (this.listeners.isEmpty()) {
                            CancellableContext cancellableContext = this.cancellableAncestor;
                            if (cancellableContext != null) {
                                cancellableContext.removeListener(this.parentListener);
                            }
                            this.parentListener = null;
                            this.listeners = null;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface CancellationListener {
        void cancelled(CancellableContext cancellableContext);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class DirectExecutor implements Executor {
        public static final /* synthetic */ DirectExecutor[] $VALUES;
        public static final DirectExecutor INSTANCE;

        static {
            DirectExecutor directExecutor = new DirectExecutor("INSTANCE", 0);
            INSTANCE = directExecutor;
            $VALUES = new DirectExecutor[]{directExecutor};
        }

        public static DirectExecutor valueOf(String str) {
            return (DirectExecutor) Enum.valueOf(DirectExecutor.class, str);
        }

        public static DirectExecutor[] values() {
            return (DirectExecutor[]) $VALUES.clone();
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "Context.DirectExecutor";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ExecutableListener implements Runnable {
        public final CancellableContext context;
        public final Executor executor;
        public final CancellationListener listener;

        public ExecutableListener(Executor executor, CancellationListener cancellationListener, CancellableContext cancellableContext) {
            this.executor = executor;
            this.listener = cancellationListener;
            this.context = cancellableContext;
        }

        public final void deliver() {
            try {
                this.executor.execute(this);
            } catch (Throwable th) {
                Context.log.log(Level.INFO, "Exception notifying context listener", th);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.listener.cancelled(this.context);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Key {
        public Object get() {
            Context context = Context.ROOT;
            ((ThreadLocalContextStorage) LazyStorage.storage).getClass();
            Context context2 = (Context) ThreadLocalContextStorage.localContext.get();
            if (context2 == null) {
                context2 = context;
            }
            if (context2 != null) {
                context = context2;
            }
            PersistentHashArrayMappedTrie$Node persistentHashArrayMappedTrie$Node = context.keyValueEntries;
            Object obj = persistentHashArrayMappedTrie$Node == null ? null : persistentHashArrayMappedTrie$Node.get(this, hashCode(), 0);
            if (obj == null) {
                return null;
            }
            return obj;
        }

        public final String toString() {
            return "io.grpc.Server";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class LazyStorage {
        public static final Storage storage;

        static {
            Storage threadLocalContextStorage;
            AtomicReference atomicReference = new AtomicReference();
            try {
                Class[] clsArr = new Class[0];
                threadLocalContextStorage = (Storage) Class.forName("io.grpc.override.ContextStorageOverride").asSubclass(Storage.class).getConstructor(null).newInstance(null);
            } catch (ClassNotFoundException e) {
                atomicReference.set(e);
                threadLocalContextStorage = new ThreadLocalContextStorage();
            } catch (Exception e2) {
                Status$$ExternalSyntheticBUOutline0.m("Storage override failed to initialize", e2);
                return;
            }
            storage = threadLocalContextStorage;
            Throwable th = (Throwable) atomicReference.get();
            if (th != null) {
                Context.log.log(Level.FINE, "Storage override doesn't exist. Using default", th);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Storage {
    }

    static {
        Context context = new Context();
        context.cancellableAncestor = null;
        context.keyValueEntries = null;
        context.generation = 0;
        VarHandle.storeStoreFence();
        ROOT = context;
    }

    public Context(Context context, PersistentHashArrayMappedTrie$Node persistentHashArrayMappedTrie$Node) {
        this.cancellableAncestor = context instanceof CancellableContext ? (CancellableContext) context : context.cancellableAncestor;
        this.keyValueEntries = persistentHashArrayMappedTrie$Node;
        int i = context.generation + 1;
        this.generation = i;
        if (i == 1000) {
            log.log(Level.SEVERE, "Context ancestry chain length is abnormally long. This suggests an error in application code. Length exceeded: 1000", (Throwable) new Exception());
        }
    }

    public static void checkNotNull(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException(String.valueOf(obj2));
        }
    }

    public Context attach() {
        ((ThreadLocalContextStorage) LazyStorage.storage).getClass();
        ThreadLocal threadLocal = ThreadLocalContextStorage.localContext;
        Context context = (Context) threadLocal.get();
        Context context2 = ROOT;
        if (context == null) {
            context = context2;
        }
        threadLocal.set(this);
        return context == null ? context2 : context;
    }

    public Throwable cancellationCause() {
        CancellableContext cancellableContext = this.cancellableAncestor;
        if (cancellableContext == null) {
            return null;
        }
        return cancellableContext.cancellationCause();
    }

    public void detach(Context context) {
        checkNotNull(context, "toAttach");
        ((ThreadLocalContextStorage) LazyStorage.storage).getClass();
        ThreadLocal threadLocal = ThreadLocalContextStorage.localContext;
        Context context2 = (Context) threadLocal.get();
        Context context3 = ROOT;
        if (context2 == null) {
            context2 = context3;
        }
        if (context2 != this) {
            ThreadLocalContextStorage.log.log(Level.SEVERE, "Context was not attached when detaching", new Throwable().fillInStackTrace());
        }
        if (context != context3) {
            threadLocal.set(context);
        } else {
            threadLocal.set(null);
        }
    }

    public Deadline getDeadline() {
        CancellableContext cancellableContext = this.cancellableAncestor;
        if (cancellableContext == null) {
            return null;
        }
        return cancellableContext.getDeadline();
    }

    public boolean isCancelled() {
        CancellableContext cancellableContext = this.cancellableAncestor;
        if (cancellableContext == null) {
            return false;
        }
        return cancellableContext.isCancelled();
    }
}
