package com.android.wm.shell.bubbles;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda11 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleStackView f$0;
    public /* synthetic */ Bubble f$1;

    public /* synthetic */ BubbleStackView$$ExternalSyntheticLambda11(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$getExpandedBubbleCleanupRunnable$55(this.f$1);
                break;
            case 1:
                this.f$0.lambda$animateInFlyoutForBubble$48(this.f$1);
                break;
            default:
                this.f$0.lambda$animateInFlyoutForBubble$51(this.f$1);
                break;
        }
    }
}
