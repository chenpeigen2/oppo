package com.android.systemui.statusbar.notification.stack.domain.interactor;

import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationStackInteractor$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ KeyguardInteractor f$1;
    public /* synthetic */ PowerInteractor f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        KeyguardInteractor keyguardInteractor = this.f$1;
        PowerInteractor powerInteractor = this.f$2;
        StateFlow statusBarState = keyguardInteractor.getStatusBarState();
        NotificationStackInteractor$isShowingOnLockscreen_delegate$lambda$2$$inlined$map$1 notificationStackInteractor$isShowingOnLockscreen_delegate$lambda$2$$inlined$map$1 = new NotificationStackInteractor$isShowingOnLockscreen_delegate$lambda$2$$inlined$map$1(0);
        notificationStackInteractor$isShowingOnLockscreen_delegate$lambda$2$$inlined$map$1.$this_unsafeTransform$inlined = statusBarState;
        VarHandle.storeStoreFence();
        Flow[] flowArr = {notificationStackInteractor$isShowingOnLockscreen_delegate$lambda$2$$inlined$map$1, powerInteractor.isAsleep()};
        NotificationStackInteractor$isShowingOnLockscreen_delegate$lambda$2$$inlined$map$1 notificationStackInteractor$isShowingOnLockscreen_delegate$lambda$2$$inlined$map$12 = new NotificationStackInteractor$isShowingOnLockscreen_delegate$lambda$2$$inlined$map$1(1);
        notificationStackInteractor$isShowingOnLockscreen_delegate$lambda$2$$inlined$map$12.$this_unsafeTransform$inlined = flowArr;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(notificationStackInteractor$isShowingOnLockscreen_delegate$lambda$2$$inlined$map$12);
    }
}
