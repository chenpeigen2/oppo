package com.oplus.systemui.statusbar.icon.ui.binder;

import com.android.systemui.statusbar.notification.icon.ui.viewbinder.StatusBarIconViewBindingFailureTracker;
import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusNotificationIconContainerViewBinder$bind$2$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ StatusBarIconViewBindingFailureTracker f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.setStatusBarFailures((Collection) obj);
        return Unit.INSTANCE;
    }
}
