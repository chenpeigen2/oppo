package com.android.wm.shell.bubbles;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleController f$0;

    public /* synthetic */ BubbleController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        BubbleController bubbleController = this.f$0;
        switch (i) {
            case 0:
                bubbleController.onInit();
                break;
            default:
                bubbleController.lambda$removeFromWindowManagerMaybe$7();
                break;
        }
    }
}
