package com.android.wm.shell.bubbles.bar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleBarMenuViewController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleBarMenuViewController f$0;

    public /* synthetic */ BubbleBarMenuViewController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        BubbleBarMenuViewController bubbleBarMenuViewController = this.f$0;
        switch (i) {
            case 0:
                bubbleBarMenuViewController.lambda$showMenu$0();
                break;
            case 1:
                bubbleBarMenuViewController.lambda$hideMenu$2();
                break;
            default:
                bubbleBarMenuViewController.lambda$setupMenu$6();
                break;
        }
    }
}
