package com.oplus.systemui.volume.view;

import com.oplus.systemui.volume.view.OplusVolumeDialogView;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusVolumeDialogView$scheduleTerminalHide$1 implements Runnable {
    public /* synthetic */ OplusVolumeDialogView.CustomDialog $dialog;
    public /* synthetic */ long $generation;
    public /* synthetic */ int $reason;
    public /* synthetic */ Ref$ObjectRef $terminalHide;
    public /* synthetic */ OplusVolumeDialogView this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.this$0.pendingTerminalHide;
        T t = this.$terminalHide.element;
        if (runnable == (t == 0 ? null : (Runnable) t)) {
            long j = this.$generation;
            OplusVolumeDialogView oplusVolumeDialogView = this.this$0;
            if (j != oplusVolumeDialogView.terminalHideGeneration) {
                return;
            }
            oplusVolumeDialogView.pendingTerminalHide = null;
            this.this$0.pendingTerminalHideRoot = null;
            if (this.this$0.getSliderState() != OplusVolumeDialogView.SliderState.SHOWING) {
                OplusVolumeDialogView.CustomDialog volumeDialog = this.this$0.getVolumeDialog();
                OplusVolumeDialogView.CustomDialog customDialog = this.$dialog;
                if (volumeDialog == customDialog && customDialog.isShowing()) {
                    this.this$0.releaseBlurResourcesAndDismiss(this.$reason);
                }
            }
        }
    }
}
