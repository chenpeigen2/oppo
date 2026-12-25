package com.oplus.systemui.volume.view;

import android.view.View;
import com.oplus.systemui.volume.utils.OplusVolumeFrameRateUtilKt;
import com.oplus.systemui.volume.view.OplusVolumeDialogView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusVolumeDialogView$schedulePanelHideEnd$finishHide$1 implements Runnable {
    public /* synthetic */ View $dialogView;
    public /* synthetic */ Ref$BooleanRef $finished;
    public /* synthetic */ List $panelRows;
    public /* synthetic */ int $reason;
    public /* synthetic */ OplusVolumeDialogView this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Ref$BooleanRef ref$BooleanRef = this.$finished;
        if (ref$BooleanRef.element) {
            return;
        }
        ref$BooleanRef.element = true;
        this.this$0.panelHideEndRunnable = null;
        OplusVolumeDialogView oplusVolumeDialogView = this.this$0;
        if (!oplusVolumeDialogView.mIsDialogAnimRunning || oplusVolumeDialogView.getSliderState() == OplusVolumeDialogView.SliderState.SHOWING) {
            return;
        }
        OplusVolumeDialogView oplusVolumeDialogView2 = this.this$0;
        oplusVolumeDialogView2.endGfxSceneIfActive(oplusVolumeDialogView2.getNewContext(), 302);
        this.this$0.doAfterHide(this.$reason, true);
        OplusVolumeFrameRateUtilKt.endFrameRateElevate(this.$dialogView, 20502);
        Iterator it = this.$panelRows.iterator();
        while (it.hasNext()) {
            ((OplusVolumeRow) it.next()).setTouchable(true);
        }
    }
}
