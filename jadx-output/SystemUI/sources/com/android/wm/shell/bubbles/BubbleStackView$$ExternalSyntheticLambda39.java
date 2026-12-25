package com.android.wm.shell.bubbles;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleStackView$$ExternalSyntheticLambda39 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleStackView f$0;
    public /* synthetic */ Consumer f$1;

    public /* synthetic */ BubbleStackView$$ExternalSyntheticLambda39(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$screenshotAnimatingOutBubbleIntoSurface$60(this.f$1);
                break;
            default:
                this.f$0.lambda$screenshotAnimatingOutBubbleIntoSurface$59(this.f$1);
                break;
        }
    }
}
