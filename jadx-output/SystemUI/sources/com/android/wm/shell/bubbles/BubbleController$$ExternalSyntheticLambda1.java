package com.android.wm.shell.bubbles;

import com.android.wm.shell.bubbles.BubbleViewInfoTask;
import com.android.wm.shell.bubbles.Bubbles;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda1 implements BubbleViewInfoTask.Callback, Bubbles.BubbleMetadataFlagListener, Bubbles.PendingIntentCanceledListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleController f$0;

    public /* synthetic */ BubbleController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.wm.shell.bubbles.Bubbles.BubbleMetadataFlagListener
    public void onBubbleMetadataFlagChanged(Bubble bubble) {
        this.f$0.onBubbleMetadataFlagChanged(bubble);
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewInfoTask.Callback
    public void onBubbleViewsReady(Bubble bubble) {
        int i = this.$r8$classId;
        BubbleController bubbleController = this.f$0;
        switch (i) {
            case 1:
                bubbleController.lambda$setUpBubbleViewsForMode$17(bubble);
                break;
            default:
                bubbleController.lambda$setUpBubbleViewsForMode$18(bubble);
                break;
        }
    }

    @Override // com.android.wm.shell.bubbles.Bubbles.PendingIntentCanceledListener
    public void onPendingIntentCanceled(Bubble bubble) {
        this.f$0.lambda$onInit$2(bubble);
    }
}
