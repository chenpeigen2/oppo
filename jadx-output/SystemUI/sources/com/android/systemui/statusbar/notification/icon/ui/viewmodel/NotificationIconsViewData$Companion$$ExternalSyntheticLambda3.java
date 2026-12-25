package com.android.systemui.statusbar.notification.icon.ui.viewmodel;

import java.util.Set;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotificationIconsViewData$Companion$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ Set f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NotificationIconInfo notificationIconInfo = (NotificationIconInfo) obj;
        return Boolean.valueOf(this.f$0.contains(new IconGroupInfo(notificationIconInfo.getSourceIcon(), notificationIconInfo.getGroupKey())));
    }
}
