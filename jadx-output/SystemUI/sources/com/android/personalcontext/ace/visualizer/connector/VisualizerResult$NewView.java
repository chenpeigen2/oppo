package com.android.personalcontext.ace.visualizer.connector;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class VisualizerResult$NewView {
    private final View view;

    public VisualizerResult$NewView(View view) {
        this.view = view;
    }

    public final View component1() {
        return this.view;
    }

    public final VisualizerResult$NewView copy(View view) {
        return new VisualizerResult$NewView(view);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VisualizerResult$NewView) && Intrinsics.areEqual(this.view, ((VisualizerResult$NewView) obj).view);
    }

    public final View getView() {
        return this.view;
    }

    public final int hashCode() {
        return this.view.hashCode();
    }

    public String toString() {
        return "NewView(view=" + this.view + ")";
    }
}
