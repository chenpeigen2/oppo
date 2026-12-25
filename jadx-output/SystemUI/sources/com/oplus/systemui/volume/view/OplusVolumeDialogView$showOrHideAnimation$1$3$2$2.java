package com.oplus.systemui.volume.view;

import android.view.ViewGroup;
import com.android.wm.shell.hierarchy.updates.HierarchySnapshot;
import com.oplus.systemui.volume.OplusVolumeDialogImpl;
import com.oplus.systemui.volume.utils.OplusVolumeFrameRateUtilKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusVolumeDialogView$showOrHideAnimation$1$3$2$2 implements Runnable {
    public /* synthetic */ ViewGroup $it;
    public /* synthetic */ boolean $toShow;
    public /* synthetic */ OplusVolumeDialogView this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.$toShow) {
            OplusVolumeDialogView oplusVolumeDialogView = this.this$0;
            oplusVolumeDialogView.endGfxSceneIfActive(oplusVolumeDialogView.getContext(), HierarchySnapshot.CHANGED_INSETS);
        }
        OplusVolumeDialogView oplusVolumeDialogView2 = this.this$0;
        boolean z = false;
        oplusVolumeDialogView2.mIsRowParentAnimRunning = false;
        OplusVolumeDialogImpl volumeInteractor = oplusVolumeDialogView2.getVolumeInteractor();
        if (this.$toShow && this.this$0.isSliderShowing()) {
            z = true;
        }
        volumeInteractor.mIsMultiRowShowing = z;
        OplusVolumeFrameRateUtilKt.endFrameRateElevate(this.$it, 20501);
    }
}
