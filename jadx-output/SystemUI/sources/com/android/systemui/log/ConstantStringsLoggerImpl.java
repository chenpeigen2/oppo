package com.android.systemui.log;

import com.android.systemui.log.core.LogLevel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ConstantStringsLoggerImpl implements ConstantStringsLogger {
    private final LogBuffer buffer;
    private final String tag;

    public ConstantStringsLoggerImpl(LogBuffer logBuffer, String str) {
        this.buffer = logBuffer;
        this.tag = str;
    }

    @Override // com.android.systemui.log.ConstantStringsLogger
    public void d(String str) {
        this.buffer.log(this.tag, LogLevel.DEBUG, str, (Throwable) null);
    }

    @Override // com.android.systemui.log.ConstantStringsLogger
    public void e(String str) {
        this.buffer.log(this.tag, LogLevel.ERROR, str, (Throwable) null);
    }

    public final LogBuffer getBuffer() {
        return this.buffer;
    }

    public final String getTag() {
        return this.tag;
    }

    @Override // com.android.systemui.log.ConstantStringsLogger
    public void v(String str) {
        this.buffer.log(this.tag, LogLevel.VERBOSE, str, (Throwable) null);
    }

    @Override // com.android.systemui.log.ConstantStringsLogger
    public void w(String str) {
        this.buffer.log(this.tag, LogLevel.WARNING, str, (Throwable) null);
    }
}
