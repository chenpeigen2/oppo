package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerShelfViewModel;
import com.android.systemui.statusbar.phone.NotificationIconContainer;
import com.android.systemui.statusbar.ui.SystemBarUtilsState;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationIconContainerShelfViewBinder {
    private final ConfigurationState configuration;
    private final StatusBarIconViewBindingFailureTracker failureTracker;
    private final SystemBarUtilsState systemBarUtilsState;
    private final NotificationIconContainerShelfViewModel viewModel;
    private final ShelfNotificationIconViewStore viewStore;

    public static Unit $r8$lambda$bIn_p9oy6cbZeQ__ChGt4gJorp4(NotificationIconContainerShelfViewBinder notificationIconContainerShelfViewBinder, Collection collection) {
        notificationIconContainerShelfViewBinder.failureTracker.setShelfFailures(collection);
        return Unit.INSTANCE;
    }

    public NotificationIconContainerShelfViewBinder(NotificationIconContainerShelfViewModel notificationIconContainerShelfViewModel, ConfigurationState configurationState, SystemBarUtilsState systemBarUtilsState, StatusBarIconViewBindingFailureTracker statusBarIconViewBindingFailureTracker, ShelfNotificationIconViewStore shelfNotificationIconViewStore) {
        this.viewModel = notificationIconContainerShelfViewModel;
        this.configuration = configurationState;
        this.systemBarUtilsState = systemBarUtilsState;
        this.failureTracker = statusBarIconViewBindingFailureTracker;
        this.viewStore = shelfNotificationIconViewStore;
    }

    public final Object bind(NotificationIconContainer notificationIconContainer, Continuation continuation) {
        NotificationIconContainerViewBinder notificationIconContainerViewBinder = NotificationIconContainerViewBinder.INSTANCE;
        Flow icons = this.viewModel.getIcons();
        ConfigurationState configurationState = this.configuration;
        SystemBarUtilsState systemBarUtilsState = this.systemBarUtilsState;
        NotificationIconContainerShelfViewBinder$$ExternalSyntheticLambda0 notificationIconContainerShelfViewBinder$$ExternalSyntheticLambda0 = new NotificationIconContainerShelfViewBinder$$ExternalSyntheticLambda0();
        notificationIconContainerShelfViewBinder$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Object objBindIcons = notificationIconContainerViewBinder.bindIcons(icons, "shelf", notificationIconContainer, configurationState, systemBarUtilsState, notificationIconContainerShelfViewBinder$$ExternalSyntheticLambda0, this.viewStore, new NotificationIconContainerViewBinder.C16432(3, null), continuation);
        return objBindIcons == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objBindIcons : Unit.INSTANCE;
    }
}
