package com.android.systemui.statusbar.notification.icon.ui.viewmodel;

import com.android.systemui.statusbar.notification.icon.domain.interactor.NotificationIconsInteractor;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationIconContainerShelfViewModel {
    private final Flow icons;

    public NotificationIconContainerShelfViewModel(CoroutineContext coroutineContext, NotificationIconsInteractor notificationIconsInteractor) {
        Flow flowFilteredNotifSet = notificationIconsInteractor.filteredNotifSet((63 & 1) != 0, (63 & 2) != 0, (63 & 4) != 0, (63 & 8) != 0, (63 & 16) != 0, (63 & 32) != 0);
        NotificationIconContainerShelfViewModel$special$$inlined$map$1 notificationIconContainerShelfViewModel$special$$inlined$map$1 = new NotificationIconContainerShelfViewModel$special$$inlined$map$1();
        notificationIconContainerShelfViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowFilteredNotifSet;
        VarHandle.storeStoreFence();
        this.icons = FlowKt.distinctUntilChanged(FlowKt.conflate(FlowKt.flowOn(notificationIconContainerShelfViewModel$special$$inlined$map$1, coroutineContext)));
    }

    public final Flow getIcons() {
        return this.icons;
    }
}
