package com.android.wm.shell.bubbles;

import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.shared.bubbles.BubbleBarLocation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleController$IBubblesImpl$1$$ExternalSyntheticLambda0 implements SingleInstanceRemoteListener.RemoteCall {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleBarLocation f$0;

    public /* synthetic */ BubbleController$IBubblesImpl$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        BubbleBarLocation bubbleBarLocation = this.f$0;
        IBubblesListener iBubblesListener = (IBubblesListener) obj;
        switch (i) {
            case 0:
                iBubblesListener.animateBubbleBarLocation(bubbleBarLocation);
                break;
            default:
                iBubblesListener.showBubbleBarDropTargetAt(bubbleBarLocation);
                break;
        }
    }
}
