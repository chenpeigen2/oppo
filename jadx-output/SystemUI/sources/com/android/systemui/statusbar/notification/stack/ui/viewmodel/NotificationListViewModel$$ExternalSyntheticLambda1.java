package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationListViewModel$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ NotificationListViewModel f$0;
    public /* synthetic */ ShadeInteractor f$1;
    public /* synthetic */ CoroutineDispatcher f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NotificationListViewModel notificationListViewModel = this.f$0;
        ShadeInteractor shadeInteractor = this.f$1;
        CoroutineDispatcher coroutineDispatcher = this.f$2;
        StateFlow shadeExpansion = shadeInteractor.getShadeExpansion();
        NotificationListViewModel$shouldHideFooterView_delegate$lambda$7$$inlined$map$1 notificationListViewModel$shouldHideFooterView_delegate$lambda$7$$inlined$map$1 = new NotificationListViewModel$shouldHideFooterView_delegate$lambda$7$$inlined$map$1(0);
        notificationListViewModel$shouldHideFooterView_delegate$lambda$7$$inlined$map$1.$this_unsafeTransform$inlined = shadeExpansion;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(notificationListViewModel.dumpWhileCollecting(FlowKt.distinctUntilChanged(notificationListViewModel$shouldHideFooterView_delegate$lambda$7$$inlined$map$1), "shouldHideFooterView"), coroutineDispatcher);
    }
}
