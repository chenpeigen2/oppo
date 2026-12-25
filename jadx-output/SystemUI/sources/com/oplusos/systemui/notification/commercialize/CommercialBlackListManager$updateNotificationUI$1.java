package com.oplusos.systemui.notification.commercialize;

import com.android.systemui.DependencyEx;
import com.android.systemui.statusbar.notification.collection.ShadeListBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class CommercialBlackListManager$updateNotificationUI$1 implements Runnable {
    public static final CommercialBlackListManager$updateNotificationUI$1 INSTANCE = new CommercialBlackListManager$updateNotificationUI$1();

    @Override // java.lang.Runnable
    public final void run() {
        ((ShadeListBuilder) DependencyEx.sDependency.getDependency(ShadeListBuilder.class)).rebuildListIfBefore(1);
    }
}
