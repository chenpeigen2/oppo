package com.android.wm.shell.bubbles.bar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleBarMenuViewController$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleBarMenuViewController f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ BubbleBarMenuViewController$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$showMenu$1(this.f$1);
                break;
            default:
                this.f$0.lambda$hideMenu$3(this.f$1);
                break;
        }
    }
}
