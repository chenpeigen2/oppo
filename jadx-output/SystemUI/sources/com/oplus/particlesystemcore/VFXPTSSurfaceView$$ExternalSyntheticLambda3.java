package com.oplus.particlesystemcore;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class VFXPTSSurfaceView$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VFXPTSSurfaceView f$0;
    public /* synthetic */ int[] f$1;
    public /* synthetic */ float[] f$2;
    public /* synthetic */ float[] f$3;

    public /* synthetic */ VFXPTSSurfaceView$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                VFXPTSSurfaceView vFXPTSSurfaceView = this.f$0;
                vFXPTSSurfaceView.mVFXRenderer.handleActionMove(this.f$1, this.f$2, this.f$3);
                break;
            case 1:
                VFXPTSSurfaceView vFXPTSSurfaceView2 = this.f$0;
                vFXPTSSurfaceView2.mVFXRenderer.handleActionMove(this.f$1, this.f$2, this.f$3);
                break;
            case 2:
                VFXPTSSurfaceView vFXPTSSurfaceView3 = this.f$0;
                vFXPTSSurfaceView3.mVFXRenderer.handleActionCancel(this.f$1, this.f$2, this.f$3);
                break;
            default:
                VFXPTSSurfaceView.$r8$lambda$XuluOmoAdzjDQF45umpuIPg96UI(this.f$0, this.f$1, this.f$2, this.f$3);
                break;
        }
    }
}
