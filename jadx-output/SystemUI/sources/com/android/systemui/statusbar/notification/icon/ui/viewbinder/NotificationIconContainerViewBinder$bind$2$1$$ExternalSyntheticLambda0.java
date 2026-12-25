package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationIconContainerViewBinder$bind$2$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarIconViewBindingFailureTracker f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker = this.f$0;
        Collection<String> collection = (Collection) obj;
        switch (i) {
            case 0:
                statusBarIconViewBindingFailureTracker.setStatusBarFailures(collection);
                break;
            default:
                statusBarIconViewBindingFailureTracker.setAodFailures(collection);
                break;
        }
        return Unit.INSTANCE;
    }
}
