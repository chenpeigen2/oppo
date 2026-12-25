package com.android.wm.shell.bubbles;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda16 implements Consumer {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BubbleController$$ExternalSyntheticLambda16(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ((Bubble) obj).cleanupViews(false);
                break;
            case 1:
                ((BubbleController) obj).removeAllBubbles(1);
                break;
            default:
                ((BubbleController) obj).unregisterBubbleStateListener();
                break;
        }
    }
}
