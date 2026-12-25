package io.grpc.internal;

import io.grpc.ChannelLogger;
import io.grpc.InternalChannelz;
import io.grpc.InternalLogId;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ChannelTracer {
    public static final Logger logger = Logger.getLogger(ChannelLogger.class.getName());
    public long channelCreationTimeNanos;
    public Collection events;
    public int eventsLogged;
    public Object lock;
    public InternalLogId logId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: io.grpc.internal.ChannelTracer$1, reason: invalid class name */
    class AnonymousClass1 extends ArrayDeque<InternalChannelz.ChannelTrace.Event> {
        final /* synthetic */ int val$maxEvents;

        public AnonymousClass1(int i) {
            this.val$maxEvents = i;
        }

        @Override // java.util.ArrayDeque, java.util.AbstractCollection, java.util.Collection, java.util.Deque, java.util.Queue
        public final boolean add(Object obj) {
            InternalChannelz.ChannelTrace.Event event = (InternalChannelz.ChannelTrace.Event) obj;
            if (size() == this.val$maxEvents) {
                removeFirst();
            }
            ChannelTracer.this.eventsLogged++;
            return super.add(event);
        }
    }

    public static void logOnly(InternalLogId internalLogId, Level level, String str) {
        Logger logger2 = logger;
        if (logger2.isLoggable(level)) {
            LogRecord logRecord = new LogRecord(level, "[" + internalLogId + "] " + str);
            logRecord.setLoggerName(logger2.getName());
            logRecord.setSourceClassName(logger2.getName());
            logRecord.setSourceMethodName("log");
            logger2.log(logRecord);
        }
    }

    public InternalLogId getLogId() {
        return this.logId;
    }
}
