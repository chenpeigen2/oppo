package com.oplus.systemui.volume.view;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusVolumeDialogView$schedulePanelHideEnd$2 implements RecyclerView.ItemAnimator.ItemAnimatorFinishedListener {
    public /* synthetic */ View $dialogView;
    public /* synthetic */ OplusVolumeDialogView$schedulePanelHideEnd$finishHide$1 $finishHide;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator.ItemAnimatorFinishedListener
    public final void onAnimationsFinished() {
        this.$dialogView.post(this.$finishHide);
    }
}
