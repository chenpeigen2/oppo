package com.android.systemui.wmshell;

import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.wmshell.BubblesManager;
import java.util.ArrayList;
import java.util.Set;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubblesManager$5$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubblesManager.AnonymousClass5 f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Consumer f$2;

    public /* synthetic */ BubblesManager$5$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                BubblesManager.AnonymousClass5 anonymousClass5 = this.f$0;
                Set set = (Set) this.f$1;
                Consumer consumer = this.f$2;
                ArrayList arrayList = new ArrayList();
                BubblesManager bubblesManager = anonymousClass5.this$0;
                for (NotificationEntry notificationEntry : bubblesManager.mCommonNotifCollection.getAllNotifs()) {
                    if (((NotificationLockscreenUserManagerImpl) bubblesManager.mNotifUserManager).isCurrentProfile(notificationEntry.getSbn().getUserId()) && set.contains(notificationEntry.getKey()) && bubblesManager.mVisualInterruptionDecisionProvider.makeAndLogBubbleDecision(notificationEntry).getShouldInterrupt() && notificationEntry.isBubble()) {
                        arrayList.add(bubblesManager.notifToBubbleEntry(notificationEntry));
                    }
                }
                consumer.accept(arrayList);
                break;
            default:
                BubblesManager.AnonymousClass5 anonymousClass52 = this.f$0;
                String str = (String) this.f$1;
                Consumer consumer2 = this.f$2;
                BubblesManager bubblesManager2 = anonymousClass52.this$0;
                NotificationEntry entry = bubblesManager2.mCommonNotifCollection.getEntry(str);
                consumer2.accept(entry == null ? null : bubblesManager2.notifToBubbleEntry(entry));
                break;
        }
    }
}
