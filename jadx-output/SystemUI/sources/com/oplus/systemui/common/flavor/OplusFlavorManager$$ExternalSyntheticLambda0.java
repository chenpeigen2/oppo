package com.oplus.systemui.common.flavor;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusFlavorManager$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusFlavorManager f$0;

    public /* synthetic */ OplusFlavorManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        OplusFlavorManager oplusFlavorManager = this.f$0;
        switch (i) {
            case 0:
                return oplusFlavorManager.getFactory();
            case 1:
                return oplusFlavorManager.getFlavorFactory().getMiniCapsuleManager();
            default:
                return oplusFlavorManager.getFlavorFactory().getPalmUnlockController();
        }
    }
}
