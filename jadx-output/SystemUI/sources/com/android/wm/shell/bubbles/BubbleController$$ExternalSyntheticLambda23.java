package com.android.wm.shell.bubbles;

import android.service.notification.NotificationListenerService;
import com.android.wm.shell.bubbles.BubbleController;
import java.util.HashMap;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda23 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ BubbleController$$ExternalSyntheticLambda23(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((BubbleController) this.f$0).lambda$restoreBubbles$8((List) this.f$1, (BubbleController.UserBubbleData) this.f$2);
                break;
            default:
                ((BubbleController.BubblesImpl) this.f$0).lambda$onRankingUpdated$13((NotificationListenerService.RankingMap) this.f$1, (HashMap) this.f$2);
                break;
        }
    }
}
