package com.android.systemui.kairos.internal;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface Scheduler {
    void schedule(int i, MuxNode muxNode);

    void scheduleIndirect(int i, MuxNode muxNode);
}
