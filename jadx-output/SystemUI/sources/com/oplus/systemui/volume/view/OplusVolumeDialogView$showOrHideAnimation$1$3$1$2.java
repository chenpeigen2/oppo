package com.oplus.systemui.volume.view;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusVolumeDialogView$showOrHideAnimation$1$3$1$2 implements Runnable {
    public /* synthetic */ int $i;
    public /* synthetic */ int $lastAnimatedRowIndex;
    public /* synthetic */ OplusVolumeRow $row;
    public /* synthetic */ Long $sideEnterGeneration;
    public /* synthetic */ boolean $toShow;
    public /* synthetic */ OplusVolumeDialogView this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.$row.setTouchable(true);
        if (this.$toShow && this.$i == this.$lastAnimatedRowIndex) {
            this.this$0.notifySideEnterAnimationEnded(this.$sideEnterGeneration);
        }
    }
}
