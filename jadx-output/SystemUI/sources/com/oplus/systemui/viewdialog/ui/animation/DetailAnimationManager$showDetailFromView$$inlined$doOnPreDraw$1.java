package com.oplus.systemui.viewdialog.ui.animation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DetailAnimationManager$showDetailFromView$$inlined$doOnPreDraw$1 implements Runnable {
    public /* synthetic */ DetailAnimationManager this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.setLaunching(true);
        DetailAnimationManager detailAnimationManager = this.this$0;
        detailAnimationManager.startLaunchAnimation(detailAnimationManager.fromData, this.this$0.targetData);
    }
}
