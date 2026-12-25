package com.oplus.systemui.notification.row.overlay;

import com.android.systemui.DependencyEx;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorEx;
import com.oplus.systemui.notification.row.overlay.NotificationInfoTextView;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NotificationInfoTextView$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NotificationInfoTextView.Companion companion = NotificationInfoTextView.Companion;
        return (NotificationMaterialColorEx) DependencyEx.sDependency.getDependency(NotificationMaterialColorEx.class);
    }
}
