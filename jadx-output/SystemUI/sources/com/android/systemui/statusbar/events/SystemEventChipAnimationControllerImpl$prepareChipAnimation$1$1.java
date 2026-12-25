package com.android.systemui.statusbar.events;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SystemEventChipAnimationControllerImpl$prepareChipAnimation$1$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ BackgroundAnimatableView $it;
    public /* synthetic */ SystemEventChipAnimationControllerImpl this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.this$0.measure(view);
        SystemEventChipAnimationControllerImpl systemEventChipAnimationControllerImpl = this.this$0;
        systemEventChipAnimationControllerImpl.updateChipBounds(this.$it, systemEventChipAnimationControllerImpl.contentInsetsProvider.getStatusBarContentAreaForCurrentRotation());
        view.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
