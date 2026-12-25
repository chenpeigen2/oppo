package com.android.systemui.statusbar.phone.ongoingcall.domain.interactor;

import com.android.systemui.statusbar.phone.ongoingcall.domain.interactor.OngoingCallStatusBarInteractor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class OngoingCallStatusBarInteractor$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ OngoingCallStatusBarInteractor f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        OngoingCallStatusBarInteractor ongoingCallStatusBarInteractor = this.f$0;
        OngoingCallStatusBarInteractor.Companion companion = OngoingCallStatusBarInteractor.Companion;
        ongoingCallStatusBarInteractor.onStatusBarSwiped();
        return Unit.INSTANCE;
    }
}
