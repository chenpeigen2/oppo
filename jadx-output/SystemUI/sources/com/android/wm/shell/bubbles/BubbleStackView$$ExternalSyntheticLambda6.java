package com.android.wm.shell.bubbles;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda6 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleStackView f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ BubbleStackView$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$setImeVisible$47(this.f$1);
                break;
            case 1:
                this.f$0.lambda$updateOverflowDotVisibility$18(this.f$1);
                break;
            default:
                this.f$0.lambda$showManageMenu$52(this.f$1);
                break;
        }
    }
}
