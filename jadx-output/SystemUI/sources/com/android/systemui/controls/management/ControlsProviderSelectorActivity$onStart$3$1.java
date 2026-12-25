package com.android.systemui.controls.management;

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsProviderSelectorActivity$onStart$3$1 extends RecyclerView.AdapterDataObserver {
    public boolean hasAnimated;
    public /* synthetic */ ControlsProviderSelectorActivity this$0;

    public final boolean getHasAnimated() {
        return this.hasAnimated;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onChanged() {
        if (this.hasAnimated) {
            return;
        }
        this.hasAnimated = true;
        ControlsAnimations controlsAnimations = ControlsAnimations.INSTANCE;
        RecyclerView recyclerView = this.this$0.recyclerView;
        if (recyclerView == null) {
            recyclerView = null;
        }
        controlsAnimations.enterAnimation(recyclerView).start();
    }

    public final void setHasAnimated(boolean z) {
        this.hasAnimated = z;
    }
}
