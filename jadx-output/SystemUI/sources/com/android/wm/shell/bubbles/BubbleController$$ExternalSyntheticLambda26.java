package com.android.wm.shell.bubbles;

import android.graphics.Point;
import com.android.wm.shell.bubbles.BubbleController;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda26 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ BubbleController$$ExternalSyntheticLambda26(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ((BubbleController) this.f$0).lambda$restoreBubbles$9((BubbleController.UserBubbleData) this.f$1, (List) obj);
                break;
            case 1:
                BubbleController.IBubblesImpl.lambda$moveDraggedBubbleToFullscreen$15((String) this.f$0, (Point) this.f$1, (BubbleController) obj);
                break;
            default:
                ((BubbleController) this.f$0).lambda$isNotificationPanelExpanded$23((Consumer) this.f$1, (Boolean) obj);
                break;
        }
    }
}
