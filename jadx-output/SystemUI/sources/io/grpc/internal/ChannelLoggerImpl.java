package io.grpc.internal;

import io.grpc.ChannelLogger;
import io.grpc.InternalChannelz;
import io.grpc.InternalLogId;
import io.grpc.internal.ChannelTracer;
import java.text.MessageFormat;
import java.util.Collection;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ChannelLoggerImpl extends ChannelLogger {
    public ChannelTracer tracer;

    public final boolean isTraceable(ChannelLogger.ChannelLogLevel channelLogLevel) {
        boolean z;
        if (channelLogLevel != ChannelLogger.ChannelLogLevel.DEBUG) {
            ChannelTracer channelTracer = this.tracer;
            synchronized (channelTracer.lock) {
                z = channelTracer.events != null;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // io.grpc.ChannelLogger
    public final void log(ChannelLogger.ChannelLogLevel channelLogLevel, String str) {
        ChannelTracer channelTracer = this.tracer;
        InternalLogId logId = channelTracer.getLogId();
        int iOrdinal = channelLogLevel.ordinal();
        Level level = iOrdinal != 1 ? (iOrdinal == 2 || iOrdinal == 3) ? Level.FINE : Level.FINEST : Level.FINER;
        if (ChannelTracer.logger.isLoggable(level)) {
            ChannelTracer.logOnly(logId, level, str);
        }
        if (!isTraceable(channelLogLevel) || channelLogLevel == ChannelLogger.ChannelLogLevel.DEBUG) {
            return;
        }
        InternalChannelz.ChannelTrace.Event.Builder description = new InternalChannelz.ChannelTrace.Event.Builder().setDescription(str);
        int iOrdinal2 = channelLogLevel.ordinal();
        InternalChannelz.ChannelTrace.Event eventBuild = description.setSeverity(iOrdinal2 != 2 ? iOrdinal2 != 3 ? InternalChannelz.ChannelTrace.Event.Severity.CT_INFO : InternalChannelz.ChannelTrace.Event.Severity.CT_ERROR : InternalChannelz.ChannelTrace.Event.Severity.CT_WARNING).setTimestampNanos(TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis())).build();
        synchronized (channelTracer.lock) {
            Collection collection = channelTracer.events;
            if (collection != null) {
                ((ChannelTracer.AnonymousClass1) collection).add(eventBuild);
            }
        }
    }

    @Override // io.grpc.ChannelLogger
    public final void log(ChannelLogger.ChannelLogLevel channelLogLevel, String str, Object... objArr) {
        Level level;
        int iOrdinal = channelLogLevel.ordinal();
        if (iOrdinal == 1) {
            level = Level.FINER;
        } else if (iOrdinal != 2 && iOrdinal != 3) {
            level = Level.FINEST;
        } else {
            level = Level.FINE;
        }
        log(channelLogLevel, (isTraceable(channelLogLevel) || ChannelTracer.logger.isLoggable(level)) ? MessageFormat.format(str, objArr) : null);
    }
}
