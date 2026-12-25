package com.android.systemui.log;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import android.os.Trace;
import android.util.Log;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import com.android.systemui.common.buffer.RingBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.MessageBuffer;
import com.android.systemui.recordissue.IssueRecordingState;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LogBuffer implements MessageBuffer {
    public static final Companion Companion = new Companion();
    public static final String DEFAULT_LOGBUFFER_TRACK_NAME = "UI Events";
    public static volatile boolean isLogBufferDisabled;
    private final RingBuffer buffer;
    public boolean frozen;
    private final LogcatEchoTracker logcatEchoTracker;
    public final int maxSize;
    private final String name;
    public final boolean systrace;
    private final String systraceTrackName;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public final void setLogBufferDisabled(boolean z) {
            LogBuffer.isLogBufferDisabled = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LogLevel.values().length];
            try {
                iArr[LogLevel.VERBOSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LogLevel.DEBUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LogLevel.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LogLevel.WARNING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LogLevel.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LogLevel.WTF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public LogBuffer(String str, int i, LogcatEchoTracker logcatEchoTracker, boolean z, String str2) {
        this.name = str;
        this.maxSize = i;
        this.logcatEchoTracker = logcatEchoTracker;
        this.systrace = z;
        this.systraceTrackName = str2;
        this.buffer = new RingBuffer(i, new LogBuffer$$ExternalSyntheticLambda1());
    }

    private final boolean getMutable() {
        return !this.frozen && this.maxSize > 0;
    }

    public final synchronized void clear() {
        this.buffer.clear();
    }

    @Override // com.android.systemui.log.core.MessageBuffer
    public synchronized void commit(LogMessage logMessage) {
        if (getMutable()) {
            echoToDesiredEndpoints(logMessage);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018 A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #0 {, blocks: (B:6:0x0005, B:7:0x0010, B:9:0x0018), top: B:17:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void dump(java.io.PrintWriter r3, int r4) {
        /*
            r2 = this;
            monitor-enter(r2)
            r0 = 0
            if (r4 > 0) goto L5
            goto L10
        L5:
            com.android.systemui.common.buffer.RingBuffer r1 = r2.buffer     // Catch: java.lang.Throwable -> L26
            int r1 = r1.getSize()     // Catch: java.lang.Throwable -> L26
            int r1 = r1 - r4
            int r0 = java.lang.Math.max(r0, r1)     // Catch: java.lang.Throwable -> L26
        L10:
            com.android.systemui.common.buffer.RingBuffer r4 = r2.buffer     // Catch: java.lang.Throwable -> L26
            int r4 = r4.getSize()     // Catch: java.lang.Throwable -> L26
        L16:
            if (r0 >= r4) goto L28
            com.android.systemui.common.buffer.RingBuffer r1 = r2.buffer     // Catch: java.lang.Throwable -> L26
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Throwable -> L26
            com.android.systemui.log.LogMessageImpl r1 = (com.android.systemui.log.LogMessageImpl) r1     // Catch: java.lang.Throwable -> L26
            r1.dump(r3)     // Catch: java.lang.Throwable -> L26
            int r0 = r0 + 1
            goto L16
        L26:
            r3 = move-exception
            goto L2a
        L28:
            monitor-exit(r2)
            return
        L2a:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L26
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.log.LogBuffer.dump(java.io.PrintWriter, int):void");
    }

    public final void echoToDesiredEndpoints(LogMessage logMessage) {
        boolean z = this.logcatEchoTracker.isBufferLoggable(this.name, logMessage.getLevel()) || this.logcatEchoTracker.isTagLoggable(logMessage.getTag(), logMessage.getLevel());
        boolean z2 = this.systrace && Trace.isTagEnabled(4096L);
        if (z || z2) {
            String str = (String) logMessage.getMessagePrinter().invoke(logMessage);
            if (z) {
                switch (WhenMappings.$EnumSwitchMapping$0[logMessage.getLevel().ordinal()]) {
                    case 1:
                        logMessage.getTag();
                        logMessage.getException();
                        break;
                    case 2:
                        Log.d(logMessage.getTag(), str, logMessage.getException());
                        break;
                    case 3:
                        Log.i(logMessage.getTag(), str, logMessage.getException());
                        break;
                    case 4:
                        Log.w(logMessage.getTag(), str, logMessage.getException());
                        break;
                    case 5:
                        Log.e(logMessage.getTag(), str, logMessage.getException());
                        break;
                    case 6:
                        Log.wtf(logMessage.getTag(), str, logMessage.getException());
                        break;
                    default:
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return;
                }
            }
            if (z2) {
                LogLevel level = logMessage.getLevel();
                String tag = logMessage.getTag();
                if (Trace.isEnabled()) {
                    Trace.instantForTrack(4096L, this.systraceTrackName, DebugInfo$$ExternalSyntheticOutline0.m(FontRequest$$ExternalSyntheticOutline0.m(this.name, " - ", level.getShortString(), " ", tag), IssueRecordingState.TAG_TITLE_DELIMITER, str));
                }
            }
        }
    }

    public final synchronized void freeze() {
        try {
            if (!this.frozen) {
                LogLevel logLevel = LogLevel.DEBUG;
                LogBuffer$$ExternalSyntheticLambda0 logBuffer$$ExternalSyntheticLambda0 = new LogBuffer$$ExternalSyntheticLambda0(2);
                Companion.getClass();
                if (!isLogBufferDisabled) {
                    LogMessage logMessageObtain = obtain("LogBuffer", logLevel, logBuffer$$ExternalSyntheticLambda0, null);
                    logMessageObtain.setStr1(this.name);
                    commit(logMessageObtain);
                }
                this.frozen = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean getFrozen() {
        return this.frozen;
    }

    public final void log(String str, LogLevel logLevel, String str2, Throwable th) {
        LogBuffer$$ExternalSyntheticLambda0 logBuffer$$ExternalSyntheticLambda0 = new LogBuffer$$ExternalSyntheticLambda0(0);
        Companion.getClass();
        if (isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = obtain(str, logLevel, logBuffer$$ExternalSyntheticLambda0, th);
        logMessageObtain.setStr1(str2);
        commit(logMessageObtain);
    }

    @Override // com.android.systemui.log.core.MessageBuffer
    public synchronized LogMessage obtain(String str, LogLevel logLevel, Function1 function1, Throwable th) {
        if (!getMutable()) {
            return LogBufferKt.FROZEN_MESSAGE;
        }
        LogMessageImpl logMessageImpl = (LogMessageImpl) this.buffer.advance();
        logMessageImpl.reset(str, logLevel, System.currentTimeMillis(), function1, th);
        return logMessageImpl;
    }

    public final synchronized void unfreeze() {
        if (this.frozen) {
            this.frozen = false;
            LogLevel logLevel = LogLevel.DEBUG;
            LogBuffer$$ExternalSyntheticLambda0 logBuffer$$ExternalSyntheticLambda0 = new LogBuffer$$ExternalSyntheticLambda0(1);
            Companion.getClass();
            if (!isLogBufferDisabled) {
                LogMessage logMessageObtain = obtain("LogBuffer", logLevel, logBuffer$$ExternalSyntheticLambda0, null);
                logMessageObtain.setStr1(this.name);
                commit(logMessageObtain);
            }
        }
    }

    public LogBuffer(String str, int i, LogcatEchoTracker logcatEchoTracker, boolean z) {
        this(str, i, logcatEchoTracker, z, 16);
    }

    public final void log(String str, LogLevel logLevel, String str2) {
        log(str, logLevel, str2, (Throwable) null);
    }

    public LogBuffer(String str, int i, LogcatEchoTracker logcatEchoTracker) {
        this(str, i, logcatEchoTracker, false, 24);
    }

    public final void log(String str, LogLevel logLevel, Function1 function1, Function1 function12, Throwable th) {
        Companion.getClass();
        if (isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = obtain(str, logLevel, function12, th);
        function1.invoke(logMessageObtain);
        commit(logMessageObtain);
    }

    public /* synthetic */ LogBuffer(String str, int i, LogcatEchoTracker logcatEchoTracker, boolean z, int i2) {
        this(str, i, logcatEchoTracker, (i2 & 8) != 0 ? true : z, DEFAULT_LOGBUFFER_TRACK_NAME);
    }

    public final void log(String str, LogLevel logLevel, Function1 function1, Function1 function12) {
        Companion.getClass();
        if (isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = obtain(str, logLevel, function12, null);
        function1.invoke(logMessageObtain);
        commit(logMessageObtain);
    }
}
