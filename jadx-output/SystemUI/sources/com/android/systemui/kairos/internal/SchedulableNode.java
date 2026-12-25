package com.android.systemui.kairos.internal;

import androidx.collection.ScatterSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface SchedulableNode {
    void adjustDirectUpstream(Scheduler scheduler, int i, int i2);

    void adjustIndirectUpstream(Scheduler scheduler, int i, int i2, ScatterSet scatterSet, ScatterSet scatterSet2);

    void moveDirectUpstreamToIndirect(Scheduler scheduler, int i, int i2, ScatterSet scatterSet);

    void moveIndirectUpstreamToDirect(Scheduler scheduler, int i, ScatterSet scatterSet, int i2);

    void removeDirectUpstream(Scheduler scheduler, int i);

    void removeIndirectUpstream(Scheduler scheduler, int i, ScatterSet scatterSet);

    void schedule(int i, EvalScope evalScope);
}
