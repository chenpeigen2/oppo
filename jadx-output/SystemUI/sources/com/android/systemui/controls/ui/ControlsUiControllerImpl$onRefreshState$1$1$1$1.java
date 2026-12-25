package com.android.systemui.controls.ui;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsUiControllerImpl$onRefreshState$1$1$1$1 implements Runnable {
    public /* synthetic */ ControlWithState $cws;
    public /* synthetic */ boolean $isLocked;
    public /* synthetic */ ControlViewHolder $it;

    @Override // java.lang.Runnable
    public final void run() {
        this.$it.bindData(this.$cws, this.$isLocked);
    }
}
