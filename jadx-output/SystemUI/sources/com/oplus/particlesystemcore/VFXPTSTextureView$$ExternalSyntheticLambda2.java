package com.oplus.particlesystemcore;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class VFXPTSTextureView$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VFXPTSTextureView f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;

    public /* synthetic */ VFXPTSTextureView$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                VFXPTSTextureView vFXPTSTextureView = this.f$0;
                vFXPTSTextureView.mVFXRenderer.handleActionDown(this.f$1, this.f$2, this.f$3);
                break;
            case 1:
                VFXPTSTextureView vFXPTSTextureView2 = this.f$0;
                vFXPTSTextureView2.mVFXRenderer.handleActionUp(this.f$1, this.f$2, this.f$3);
                break;
            case 2:
                VFXPTSTextureView.m10093$r8$lambda$yU8v9F1SmlksOakflEplteKSfQ(this.f$0, this.f$1, this.f$2, this.f$3);
                break;
            case 3:
                VFXPTSTextureView.m10092$r8$lambda$hDXFpYFAfx9Vf4YaGYqBl8gp8w(this.f$0, this.f$1, this.f$2, this.f$3);
                break;
            default:
                VFXPTSTextureView.$r8$lambda$5kEw9qIOB6qPlpprcvJrfAt6K9E(this.f$0, this.f$1, this.f$2, this.f$3);
                break;
        }
    }
}
