package io.perfmark;

import java.io.Closeable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TaskCloseable implements Closeable {
    public static final TaskCloseable INSTANCE = new TaskCloseable();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        PerfMark.impl.getClass();
    }
}
