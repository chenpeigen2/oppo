package com.android.wm.shell.bubbles.bar;

import com.android.wm.shell.bubbles.BubbleViewProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleBarLayerView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleBarLayerView f$0;
    public /* synthetic */ BubbleViewProvider f$1;
    public /* synthetic */ Runnable f$2;

    public /* synthetic */ BubbleBarLayerView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$collapse$7(this.f$1, this.f$2);
                break;
            default:
                this.f$0.lambda$animateConvert$5(this.f$1, this.f$2);
                break;
        }
    }
}
