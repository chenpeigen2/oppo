package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class NotificationActivityStarterScope {
    private final NotificationActivityStarter starter;
    private final OnboardingAffordanceView view;

    public NotificationActivityStarterScope(NotificationActivityStarter notificationActivityStarter, OnboardingAffordanceView onboardingAffordanceView) {
        this.starter = notificationActivityStarter;
        this.view = onboardingAffordanceView;
    }

    public final Object startSettingsIntent(NotificationActivityStarter.SettingsIntent settingsIntent, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        OnboardingAffordanceView onboardingAffordanceView = this.view;
        NotificationActivityStarterScope$startSettingsIntent$2$1 notificationActivityStarterScope$startSettingsIntent$2$1 = new NotificationActivityStarterScope$startSettingsIntent$2$1();
        notificationActivityStarterScope$startSettingsIntent$2$1.$k = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        onboardingAffordanceView.setOnActivityLaunchEndListener(notificationActivityStarterScope$startSettingsIntent$2$1);
        this.starter.startSettingsIntent(this.view, settingsIntent);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }
}
