package com.oplus.systemui.qs.base.seek;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQsVolumeSliderController$volumeUnchangeUpdate$1$1 implements Runnable {
    public /* synthetic */ int $flags;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQsVolumeSliderController this$0;

    public /* synthetic */ OplusQsVolumeSliderController$volumeUnchangeUpdate$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.layout.ensureTouchAnimation();
                OplusQsSliderTouchAnimationDelegate touchAnimationDelegate = this.this$0.layout.getTouchAnimationDelegate();
                if (touchAnimationDelegate != null) {
                    touchAnimationDelegate.handleSimulateEventCode(this.$flags);
                    break;
                }
                break;
            case 1:
                ((OplusQsBaseToggleSliderLayout) this.this$0.mView).setMax(this.$flags);
                break;
            default:
                ((OplusQsBaseToggleSliderLayout) this.this$0.mView).setMin(this.$flags);
                break;
        }
    }
}
