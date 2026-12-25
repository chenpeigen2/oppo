package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.domain.interactor.RemoteInputInteractor;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.stack.domain.interactor.NotificationStackInteractor;
import com.android.systemui.statusbar.policy.domain.interactor.UserSetupInteractor;
import com.android.systemui.util.ui.AnimatedValueKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationListViewModel$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ NotificationListViewModel f$0;
    public /* synthetic */ ActiveNotificationsInteractor f$1;
    public /* synthetic */ UserSetupInteractor f$2;
    public /* synthetic */ NotificationStackInteractor f$3;
    public /* synthetic */ ShadeInteractor f$4;
    public /* synthetic */ RemoteInputInteractor f$5;
    public /* synthetic */ CoroutineDispatcher f$6;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NotificationListViewModel notificationListViewModel = this.f$0;
        ActiveNotificationsInteractor activeNotificationsInteractor = this.f$1;
        UserSetupInteractor userSetupInteractor = this.f$2;
        NotificationStackInteractor notificationStackInteractor = this.f$3;
        ShadeInteractor shadeInteractor = this.f$4;
        RemoteInputInteractor remoteInputInteractor = this.f$5;
        return FlowKt.flowOn(notificationListViewModel.dumpWhileCollecting(AnimatedValueKt.toAnimatedValueFlow(com.android.systemui.util.kotlin.FlowKt.sample(FlowKt.distinctUntilChanged(FlowKt.combine(activeNotificationsInteractor.getAreAnyNotificationsPresent(), userSetupInteractor.isUserSetUp(), notificationStackInteractor.isShowingOnLockscreen(), shadeInteractor.isQsFullscreen(), remoteInputInteractor.isRemoteInputActive(), new NotificationListViewModel$shouldIncludeFooterView$2$1(null)), new NotificationListViewModel$$ExternalSyntheticLambda9(0)), FlowKt.onStart(FlowKt.combine(shadeInteractor.isShadeFullyExpanded(), shadeInteractor.isShadeTouchable(), NotificationListViewModel$shouldIncludeFooterView$2$5.INSTANCE), new NotificationListViewModel$shouldIncludeFooterView$2$6(2, null)), new NotificationListViewModel$shouldIncludeFooterView$2$7(3, null))), "shouldIncludeFooterView"), this.f$6);
    }
}
