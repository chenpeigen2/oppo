package com.android.systemui.statusbar.notification;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ConversationNotificationManager$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ConversationNotificationManager f$0;

    public /* synthetic */ ConversationNotificationManager$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        ConversationNotificationManager conversationNotificationManager = this.f$0;
        switch (i) {
            case 0:
                return ConversationNotificationManager.$r8$lambda$DHMWDf3arOtCjBdCik6q7aEbYSc(conversationNotificationManager, (Map.Entry) obj);
            default:
                return conversationNotificationManager.notifCollection.getEntry((String) obj);
        }
    }
}
