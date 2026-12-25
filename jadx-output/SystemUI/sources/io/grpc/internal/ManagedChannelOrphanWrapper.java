package io.grpc.internal;

import com.google.common.base.MoreObjects;
import io.grpc.ManagedChannel;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ManagedChannelOrphanWrapper extends ManagedChannel {
    public ManagedChannelImpl delegate;
    public ManagedChannelReference phantom;
    public static final ReferenceQueue refqueue = new ReferenceQueue();
    public static final ConcurrentMap refs = new ConcurrentHashMap();
    public static final Logger logger = Logger.getLogger(ManagedChannelOrphanWrapper.class.getName());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ManagedChannelReference extends WeakReference {
        public static final boolean ENABLE_ALLOCATION_TRACKING = Boolean.parseBoolean(System.getProperty("io.grpc.ManagedChannel.enableAllocationTracking", "true"));
        public static final RuntimeException missingCallSite;
        public Reference allocationSite;
        public String channelStr;
        public ReferenceQueue refqueue;
        public ConcurrentMap refs;
        public AtomicBoolean shutdown;

        static {
            RuntimeException runtimeException = new RuntimeException("ManagedChannel allocation site not recorded.  Set -Dio.grpc.ManagedChannel.enableAllocationTracking=true to enable it");
            runtimeException.setStackTrace(new StackTraceElement[0]);
            missingCallSite = runtimeException;
        }

        public static void cleanQueue(ReferenceQueue referenceQueue) {
            while (true) {
                ManagedChannelReference managedChannelReference = (ManagedChannelReference) referenceQueue.poll();
                if (managedChannelReference == null) {
                    return;
                }
                RuntimeException runtimeException = (RuntimeException) managedChannelReference.allocationSite.get();
                super.clear();
                managedChannelReference.refs.remove(managedChannelReference);
                managedChannelReference.allocationSite.clear();
                if (!managedChannelReference.shutdown.get()) {
                    Level level = Level.SEVERE;
                    Logger logger = ManagedChannelOrphanWrapper.logger;
                    if (logger.isLoggable(level)) {
                        LogRecord logRecord = new LogRecord(level, "*~*~*~ Previous channel {0} was garbage collected without being shut down! ~*~*~*" + System.getProperty("line.separator") + "    Make sure to call shutdown()/shutdownNow()");
                        logRecord.setLoggerName(logger.getName());
                        logRecord.setParameters(new Object[]{managedChannelReference.channelStr});
                        logRecord.setThrown(runtimeException);
                        logger.log(logRecord);
                    }
                }
            }
        }

        @Override // java.lang.ref.Reference
        public final void clear() {
            super.clear();
            this.refs.remove(this);
            this.allocationSite.clear();
            cleanQueue(this.refqueue);
        }
    }

    @Override // io.grpc.ManagedChannel
    public final boolean awaitTermination() {
        return this.delegate.awaitTermination();
    }

    @Override // io.grpc.ManagedChannel
    public final ManagedChannel shutdownNow() {
        ManagedChannelReference managedChannelReference = this.phantom;
        if (!managedChannelReference.shutdown.getAndSet(true)) {
            managedChannelReference.clear();
        }
        ManagedChannelImpl managedChannelImpl = this.delegate;
        managedChannelImpl.shutdownNow();
        return managedChannelImpl;
    }

    public final String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add(this.delegate, "delegate");
        return stringHelper.toString();
    }
}
