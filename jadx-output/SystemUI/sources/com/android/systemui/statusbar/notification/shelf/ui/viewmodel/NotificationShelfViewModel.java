package com.android.systemui.statusbar.notification.shelf.ui.viewmodel;

import com.android.systemui.statusbar.notification.row.ui.viewmodel.ActivatableNotificationViewModel;
import com.android.systemui.statusbar.notification.shelf.domain.interactor.NotificationShelfInteractor;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationShelfViewModel implements ActivatableNotificationViewModel {
    public final /* synthetic */ ActivatableNotificationViewModel $$delegate_0;
    private final NotificationShelfInteractor interactor;
    private final Lazy isAlignedToEnd$delegate;
    private final Flow isBlurSupported;

    public NotificationShelfViewModel(NotificationShelfInteractor notificationShelfInteractor, WindowRootViewBlurInteractor windowRootViewBlurInteractor, ActivatableNotificationViewModel activatableNotificationViewModel) {
        this.$$delegate_0 = activatableNotificationViewModel;
        this.interactor = notificationShelfInteractor;
        NotificationShelfViewModel$$ExternalSyntheticLambda0 notificationShelfViewModel$$ExternalSyntheticLambda0 = new NotificationShelfViewModel$$ExternalSyntheticLambda0();
        VarHandle.storeStoreFence();
        this.isAlignedToEnd$delegate = LazyKt__LazyJVMKt.lazy(notificationShelfViewModel$$ExternalSyntheticLambda0);
        this.isBlurSupported = windowRootViewBlurInteractor.isBlurCurrentlySupported();
    }

    public final Flow getCanModifyColorOfNotifications() {
        Flow flowIsShelfStatic = this.interactor.isShelfStatic();
        NotificationShelfViewModel$special$$inlined$map$1 notificationShelfViewModel$special$$inlined$map$1 = new NotificationShelfViewModel$special$$inlined$map$1();
        notificationShelfViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowIsShelfStatic;
        VarHandle.storeStoreFence();
        return notificationShelfViewModel$special$$inlined$map$1;
    }

    public final Flow isAlignedToEnd() {
        return (Flow) this.isAlignedToEnd$delegate.getValue();
    }

    public final Flow isBlurSupported() {
        return this.isBlurSupported;
    }

    public final Flow isClickable() {
        return this.interactor.isShowingOnKeyguard();
    }

    @Override // com.android.systemui.statusbar.notification.row.ui.viewmodel.ActivatableNotificationViewModel
    public Flow isTouchable() {
        return this.$$delegate_0.isTouchable();
    }

    public final void onShelfClicked() {
        this.interactor.goToLockedShadeFromShelf();
    }
}
