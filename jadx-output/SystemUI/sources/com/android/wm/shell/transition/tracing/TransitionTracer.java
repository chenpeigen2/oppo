package com.android.wm.shell.transition.tracing;

import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface TransitionTracer {
    void logAborted(int i);

    void logDispatched(int i, Transitions.TransitionHandler transitionHandler);

    void logMergeRequested(int i, int i2);

    void logMerged(int i, int i2);
}
