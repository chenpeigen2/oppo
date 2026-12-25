package com.oplus.systemui.statusbar.notification.row;

import com.android.systemui.DependencyEx;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorEx;
import com.oplus.systemui.statusbar.notification.row.NotificationBackgroundViewExtImp;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationBackgroundViewExtImp$$ExternalSyntheticLambda1 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NotificationBackgroundViewExtImp.Companion companion = NotificationBackgroundViewExtImp.Companion;
        return (NotificationMaterialColorEx) DependencyEx.sDependency.getDependency(NotificationMaterialColorEx.class);
    }
}
