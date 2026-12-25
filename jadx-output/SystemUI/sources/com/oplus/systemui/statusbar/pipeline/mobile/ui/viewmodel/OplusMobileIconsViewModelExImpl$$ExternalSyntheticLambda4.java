package com.oplus.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusMobileIconsViewModelExImpl f$0;

    public /* synthetic */ OplusMobileIconsViewModelExImpl$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        OplusMobileIconsViewModelExImpl oplusMobileIconsViewModelExImpl = this.f$0;
        switch (i) {
            case 0:
                StateFlow stateFlow = oplusMobileIconsViewModelExImpl.icons;
                if (stateFlow == null) {
                    stateFlow = null;
                }
                return FlowKt.transformLatest(FlowKt.combine(stateFlow, oplusMobileIconsViewModelExImpl.getStackedSubscriptionIds(), new OplusMobileIconsViewModelExImpl$isStackedIconsEnable$2$1(3, null)), new OplusMobileIconsViewModelExImpl$isStackedIconsEnable_delegate$lambda$14$$inlined$flatMapLatest$1(3, null));
            case 1:
                return OplusMobileIconsViewModelExImpl.$r8$lambda$7PlrvDv7zpNCnhMmoknp5CpToGo(oplusMobileIconsViewModelExImpl);
            case 2:
                return OplusMobileIconsViewModelExImpl.$r8$lambda$361m55kHpFYyufhE5MunB2k98qU(oplusMobileIconsViewModelExImpl);
            case 3:
                return OplusMobileIconsViewModelExImpl.$r8$lambda$BUiRSZ2sFHYuBkm1jl7JMWXy7qw(oplusMobileIconsViewModelExImpl);
            default:
                return OplusMobileIconsViewModelExImpl.$r8$lambda$vVtpdO_i8TiTuYHazyFh1P5JVUY(oplusMobileIconsViewModelExImpl);
        }
    }
}
