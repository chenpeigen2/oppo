package com.oplus.zoom.common;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ZoomDCSManager$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ZoomDCSManager f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ ZoomDCSManager$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$onSimpleModeSwitch$1(this.f$1);
                break;
            case 1:
                this.f$0.lambda$onGameShrinkSwitch$2(this.f$1);
                break;
            case 2:
                this.f$0.lambda$onExchangeAppSwitch$5(this.f$1);
                break;
            case 3:
                this.f$0.lambda$onZoomShareSwitch$3(this.f$1);
                break;
            case 4:
                this.f$0.lambda$onAlphaAdjustSwitch$6(this.f$1);
                break;
            default:
                this.f$0.lambda$onGameRedirectSwitch$4(this.f$1);
                break;
        }
    }
}
