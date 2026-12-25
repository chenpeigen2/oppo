package com.android.systemui.statusbar.notification.emptyshade.ui.viewmodel;

import com.android.systemui.shared.notifications.domain.interactor.NotificationSettingsInteractor;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class EmptyShadeViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ ZenModeInteractor f$1;
    public /* synthetic */ CoroutineDispatcher f$2;

    public /* synthetic */ EmptyShadeViewModel$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                EmptyShadeViewModel emptyShadeViewModel = (EmptyShadeViewModel) this.f$0;
                ZenModeInteractor zenModeInteractor = this.f$1;
                return FlowKt.flowOn(emptyShadeViewModel.dumpWhileCollecting(zenModeInteractor.getAreNotificationsHiddenInShade(), "areNotificationsHiddenInShade"), this.f$2);
            case 1:
                ZenModeInteractor zenModeInteractor2 = this.f$1;
                EmptyShadeViewModel emptyShadeViewModel2 = (EmptyShadeViewModel) this.f$0;
                return FlowKt.flowOn(FlowKt.combine(zenModeInteractor2.getModesHidingNotifications(), emptyShadeViewModel2.getPrimaryLocale(), new EmptyShadeViewModel$text$2$1(emptyShadeViewModel2, null)), this.f$2);
            default:
                ZenModeInteractor zenModeInteractor3 = this.f$1;
                NotificationSettingsInteractor notificationSettingsInteractor = (NotificationSettingsInteractor) this.f$0;
                return FlowKt.flowOn(FlowKt.combine(zenModeInteractor3.getModesHidingNotifications(), notificationSettingsInteractor.isNotificationHistoryEnabled(), new EmptyShadeViewModel$onClick$2$1(3, null)), this.f$2);
        }
    }
}
