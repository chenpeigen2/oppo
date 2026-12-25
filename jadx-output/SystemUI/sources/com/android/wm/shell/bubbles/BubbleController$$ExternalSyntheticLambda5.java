package com.android.wm.shell.bubbles;

import com.android.wm.shell.onehanded.OneHandedController;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda5 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleController f$0;

    public /* synthetic */ BubbleController$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        BubbleController bubbleController = this.f$0;
        switch (i) {
            case 0:
                bubbleController.registerOneHandedState((OneHandedController) obj);
                break;
            default:
                bubbleController.lambda$loadOverflowBubblesFromDisk$14((Bubble) obj);
                break;
        }
    }
}
