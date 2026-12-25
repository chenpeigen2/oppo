package com.oplus.systemui.volume.view;

import android.view.ViewGroup;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusVolumeDialogView$scheduleTerminalHide$2 implements Runnable {
    public /* synthetic */ long $generation;
    public /* synthetic */ ViewGroup $root;
    public /* synthetic */ Ref$ObjectRef $terminalHide;
    public /* synthetic */ Ref$ObjectRef $waitForInvisibleFrame;
    public /* synthetic */ OplusVolumeDialogView this$0;

    @Override // java.lang.Runnable
    public final void run() {
        long j = this.$generation;
        OplusVolumeDialogView oplusVolumeDialogView = this.this$0;
        if (j == oplusVolumeDialogView.terminalHideGeneration) {
            Runnable runnable = oplusVolumeDialogView.pendingTerminalHide;
            T t = this.$waitForInvisibleFrame.element;
            if (runnable != (t == 0 ? null : (Runnable) t)) {
                return;
            }
            OplusVolumeDialogView oplusVolumeDialogView2 = this.this$0;
            T t2 = this.$terminalHide.element;
            oplusVolumeDialogView2.pendingTerminalHide = t2 == 0 ? null : (Runnable) t2;
            this.this$0.pendingTerminalHideRoot = this.$root;
            ViewGroup viewGroup = this.$root;
            T t3 = this.$terminalHide.element;
            viewGroup.postOnAnimation(t3 != 0 ? (Runnable) t3 : null);
        }
    }
}
