package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.notification.SourceType;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class HeadsUpAppearanceController$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ HeadsUpAppearanceController f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        HeadsUpAppearanceController headsUpAppearanceController = this.f$0;
        NotificationEntry notificationEntry = (NotificationEntry) obj;
        SourceType sourceType = HeadsUpAppearanceController.HEADS_UP;
        HeadsUpAppearanceController.updateHeader(notificationEntry.getRow());
        headsUpAppearanceController.updateHeadsUpAndPulsingRoundness(notificationEntry.getRow());
    }
}
