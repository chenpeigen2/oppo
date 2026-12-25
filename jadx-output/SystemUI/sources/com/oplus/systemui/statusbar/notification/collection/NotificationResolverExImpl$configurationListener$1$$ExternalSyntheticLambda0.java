package com.oplus.systemui.statusbar.notification.collection;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationResolverExImpl$configurationListener$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ NotificationResolverExImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.packages.evictAll();
        return Unit.INSTANCE;
    }
}
