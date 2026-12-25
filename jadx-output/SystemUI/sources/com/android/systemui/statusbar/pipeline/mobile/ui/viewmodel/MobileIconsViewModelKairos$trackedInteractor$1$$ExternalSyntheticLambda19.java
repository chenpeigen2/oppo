package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairos;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda19 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ MobileIconsViewModelKairos$trackedInteractor$1$$ExternalSyntheticLambda19(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        State state;
        State state2;
        switch (this.$r8$classId) {
            case 0:
                MobileIconInteractorKairos mobileIconInteractorKairos = (MobileIconInteractorKairos) obj2;
                return (mobileIconInteractorKairos == null || (state = (State) this.f$0.invoke(mobileIconInteractorKairos)) == null) ? StateKt.stateOf(this.f$1) : state;
            default:
                MobileIconViewModelKairos mobileIconViewModelKairos = (MobileIconViewModelKairos) obj2;
                return (mobileIconViewModelKairos == null || (state2 = (State) this.f$0.invoke(mobileIconViewModelKairos)) == null) ? StateKt.stateOf(this.f$1) : state2;
        }
    }
}
