package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import com.android.systemui.statusbar.phone.NotificationIconContainer;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AodNotificationIconsElementProvider$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ CoroutineScope f$0;
    public /* synthetic */ AodNotificationIconsElementProvider f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CoroutineScope coroutineScope = this.f$0;
        AodNotificationIconsElementProvider aodNotificationIconsElementProvider = this.f$1;
        NotificationIconContainer notificationIconContainer = new NotificationIconContainer((Context) obj, null);
        BuildersKt.launch$default(coroutineScope, null, null, new AodNotificationIconsElementProvider$AodNotificationIcons$2$1$1$1$1(notificationIconContainer, aodNotificationIconsElementProvider, null), 3);
        return notificationIconContainer;
    }
}
