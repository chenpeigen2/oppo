package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.systemui.common.shared.model.NotificationContainerBounds;
import com.android.systemui.util.kotlin.Utils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SharedNotificationContainerViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SharedNotificationContainerViewModel f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ SharedNotificationContainerViewModel$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                SharedNotificationContainerViewModel sharedNotificationContainerViewModel = this.f$0;
                return sharedNotificationContainerViewModel.dumpValue(FlowKt.stateIn(FlowExtKt.flowName(FlowKt.combine(sharedNotificationContainerViewModel.isOnLockscreenWithoutShade, sharedNotificationContainerViewModel.keyguardInteractor.getNotificationContainerBounds(), sharedNotificationContainerViewModel.paddingTopDimen, FlowKt.onStart(Utils.Companion.sample(sharedNotificationContainerViewModel.interactor.getTopPosition(), sharedNotificationContainerViewModel.keyguardTransitionInteractor.isInTransition(), sharedNotificationContainerViewModel.shadeInteractor.getQsExpansion()), new SharedNotificationContainerViewModel$bounds$2$1(2, null)), new SharedNotificationContainerViewModel$bounds$2$2(sharedNotificationContainerViewModel, null)), "bounds"), (CoroutineScope) this.f$1, SharingStarted.Companion.getLazily(), new NotificationContainerBounds()), "bounds");
            default:
                SharedNotificationContainerViewModel sharedNotificationContainerViewModel2 = this.f$0;
                sharedNotificationContainerViewModel2.mediaDataManager.removeListener((SharedNotificationContainerViewModel$hasActiveMedia$1$listener$1) this.f$1);
                return Unit.INSTANCE;
        }
    }
}
