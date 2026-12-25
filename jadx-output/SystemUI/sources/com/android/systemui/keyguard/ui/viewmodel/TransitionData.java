package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.ui.view.layout.blueprints.transitions.IntraBlueprintTransition;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TransitionData {
    private final IntraBlueprintTransition.Config config;
    public final long start;

    public TransitionData(IntraBlueprintTransition.Config config, long j) {
        this.config = config;
        this.start = j;
    }

    public final IntraBlueprintTransition.Config component1() {
        return this.config;
    }

    public final TransitionData copy(IntraBlueprintTransition.Config config, long j) {
        return new TransitionData(config, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransitionData)) {
            return false;
        }
        TransitionData transitionData = (TransitionData) obj;
        return Intrinsics.areEqual(this.config, transitionData.config) && this.start == transitionData.start;
    }

    public final IntraBlueprintTransition.Config getConfig() {
        return this.config;
    }

    public final long getStart() {
        return this.start;
    }

    public final int hashCode() {
        return Long.hashCode(this.start) + (this.config.hashCode() * 31);
    }

    public String toString() {
        return "TransitionData(config=" + this.config + ", start=" + this.start + ")";
    }
}
