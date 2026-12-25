package com.android.systemui.statusbar.notification.footer.ui.viewmodel;

import com.android.systemui.shared.notifications.domain.interactor.NotificationSettingsInteractor;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class FooterViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ NotificationSettingsInteractor f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Flow flowIsNotificationHistoryEnabled = this.f$0.isNotificationHistoryEnabled();
        FooterViewModel$special$$inlined$map$1 footerViewModel$special$$inlined$map$1 = new FooterViewModel$special$$inlined$map$1(1);
        footerViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowIsNotificationHistoryEnabled;
        VarHandle.storeStoreFence();
        return footerViewModel$special$$inlined$map$1;
    }
}
