package com.oplus.systemui.keyguard.anim;

import android.content.Intent;
import android.os.UserHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class WidgetActivityStarter$performActionAfterKeyguardDismissed$onDismissAction$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ WidgetActivityStarter f$0;
    public /* synthetic */ Intent f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        WidgetActivityStarter widgetActivityStarter = this.f$0;
        widgetActivityStarter.context.startActivityAsUser(this.f$1, new UserHandle(widgetActivityStarter.userTracker.getUserId()));
        return 0;
    }
}
