package com.android.systemui.log;

import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.MessageBuffer;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LogcatOnlyMessageBuffer implements MessageBuffer {
    public static final Companion Companion = new Companion();
    public final int maxMessageCount;
    private final ArrayDeque messages;
    private final LogLevel targetLogLevel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public LogcatOnlyMessageBuffer(LogLevel logLevel, int i) {
        this.targetLogLevel = logLevel;
        this.maxMessageCount = i;
        this.messages = new ArrayDeque(i);
    }

    @Override // com.android.systemui.log.core.MessageBuffer
    public void commit(LogMessage logMessage) {
        if (logMessage.getLevel().compareTo(this.targetLogLevel) >= 0) {
            logMessage.getLevel().getLogcatFunc().invoke(logMessage.getTag(), (String) logMessage.getMessagePrinter().invoke(logMessage), logMessage.getException());
        }
        if (logMessage instanceof LogMessageImpl) {
            ((LogMessageImpl) logMessage).reset("UnknownTag", LogLevel.DEBUG, 0L, LogMessageImplKt.DEFAULT_PRINTER, null);
            synchronized (this.messages) {
                if (this.messages.getSize() < this.maxMessageCount) {
                    this.messages.addLast(logMessage);
                }
            }
        }
    }

    @Override // com.android.systemui.log.core.MessageBuffer
    public LogMessage obtain(String str, LogLevel logLevel, Function1 function1, Throwable th) {
        LogMessageImpl logMessageImplCreate;
        synchronized (this.messages) {
            logMessageImplCreate = (LogMessageImpl) this.messages.removeFirstOrNull();
        }
        if (logMessageImplCreate == null) {
            logMessageImplCreate = LogMessageImpl.Factory.create();
        }
        LogMessageImpl logMessageImpl = logMessageImplCreate;
        logMessageImpl.reset(str, logLevel, System.currentTimeMillis(), function1, th);
        return logMessageImpl;
    }

    public LogcatOnlyMessageBuffer(LogLevel logLevel) {
        this(logLevel, 4);
    }
}
