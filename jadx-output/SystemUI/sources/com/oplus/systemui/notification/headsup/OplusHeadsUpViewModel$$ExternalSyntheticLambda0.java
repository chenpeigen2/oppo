package com.oplus.systemui.notification.headsup;

import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.notification.stack.domain.interactor.NotificationStackInteractor;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusHeadsUpViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ NotificationStackInteractor f$0;
    public /* synthetic */ ShadeInteractor f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Flow[] flowArr = {this.f$0.isShowingOnLockscreen(), this.f$1.isShadeFullyCollapsed()};
        OplusHeadsUpViewModel$headsUpAnimationsEnabled_delegate$lambda$1$$inlined$combine$1 oplusHeadsUpViewModel$headsUpAnimationsEnabled_delegate$lambda$1$$inlined$combine$1 = new OplusHeadsUpViewModel$headsUpAnimationsEnabled_delegate$lambda$1$$inlined$combine$1();
        oplusHeadsUpViewModel$headsUpAnimationsEnabled_delegate$lambda$1$$inlined$combine$1.$flows$inlined = flowArr;
        VarHandle.storeStoreFence();
        return oplusHeadsUpViewModel$headsUpAnimationsEnabled_delegate$lambda$1$$inlined$combine$1;
    }
}
