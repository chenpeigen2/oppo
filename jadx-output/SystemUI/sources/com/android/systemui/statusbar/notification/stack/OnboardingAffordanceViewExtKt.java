package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class OnboardingAffordanceViewExtKt {
    public static final Object activityStarterScope(OnboardingAffordanceView onboardingAffordanceView, NotificationActivityStarter notificationActivityStarter, Function2 function2, Continuation continuation) {
        Object objInvoke = function2.invoke(new NotificationActivityStarterScope(notificationActivityStarter, onboardingAffordanceView), continuation);
        return objInvoke == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
    }

    public static final Flow getOnDismissClicked(OnboardingAffordanceView onboardingAffordanceView) {
        return FlowConflatedKt.conflatedCallbackFlow(new OnboardingAffordanceViewExtKt$onDismissClicked$1(onboardingAffordanceView, null));
    }

    public static final Flow getOnTurnOnClicked(OnboardingAffordanceView onboardingAffordanceView) {
        return FlowConflatedKt.conflatedCallbackFlow(new OnboardingAffordanceViewExtKt$onTurnOnClicked$1(onboardingAffordanceView, null));
    }
}
