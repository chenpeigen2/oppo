package com.oplus.systemui.statusbar.notification.stack;

import com.android.systemui.DependencyEx;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorEx;
import com.oplus.systemui.statusbar.notification.stack.OplusNotificationChildrenContainerOverlayExImpl;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusNotificationChildrenContainerOverlayExImpl$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusNotificationChildrenContainerOverlayExImpl.Companion companion = OplusNotificationChildrenContainerOverlayExImpl.Companion;
        return (NotificationMaterialColorEx) DependencyEx.sDependency.getDependency(NotificationMaterialColorEx.class);
    }
}
