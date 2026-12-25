package com.android.wm.shell.bubbles;

import com.android.wm.shell.bubbles.BubbleController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BubbleController$IBubblesImpl$$ExternalSyntheticLambda3 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleController.IBubblesImpl f$0;

    public /* synthetic */ BubbleController$IBubblesImpl$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        BubbleController.IBubblesImpl iBubblesImpl = this.f$0;
        BubbleController bubbleController = (BubbleController) obj;
        switch (i) {
            case 0:
                iBubblesImpl.lambda$collapseBubbles$7(bubbleController);
                break;
            case 1:
                iBubblesImpl.lambda$showExpandedView$14(bubbleController);
                break;
            default:
                iBubblesImpl.lambda$new$0(bubbleController);
                break;
        }
    }
}
