package com.android.systemui.statusbar.notification.stack;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class StackStateAnimator$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StackStateAnimator f$0;
    public /* synthetic */ String f$1;

    public /* synthetic */ StackStateAnimator$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                StackStateAnimator stackStateAnimator = this.f$0;
                stackStateAnimator.mLogger.appearAnimationEnded(this.f$1);
                break;
            default:
                StackStateAnimator stackStateAnimator2 = this.f$0;
                stackStateAnimator2.mLogger.appearAnimationEnded(this.f$1);
                break;
        }
    }
}
