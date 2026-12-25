package com.android.systemui.controls.management;

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsEditingActivity$setUpList$adapter$1$1 extends RecyclerView.AdapterDataObserver {
    public /* synthetic */ RecyclerView $recyclerView;
    public boolean hasAnimated;

    public final boolean getHasAnimated() {
        return this.hasAnimated;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onChanged() {
        if (this.hasAnimated) {
            return;
        }
        this.hasAnimated = true;
        ControlsAnimations.INSTANCE.enterAnimation(this.$recyclerView).start();
    }

    public final void setHasAnimated(boolean z) {
        this.hasAnimated = z;
    }
}
