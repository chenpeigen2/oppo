package com.android.wm.shell.windowdecor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FullscreenTaskIndicatorManager$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FullscreenTaskIndicatorManager f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;

    public /* synthetic */ FullscreenTaskIndicatorManager$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$handleMotionEvent$3(this.f$1, this.f$2);
                break;
            default:
                this.f$0.lambda$handleMotionEvent$5(this.f$1, this.f$2);
                break;
        }
    }
}
