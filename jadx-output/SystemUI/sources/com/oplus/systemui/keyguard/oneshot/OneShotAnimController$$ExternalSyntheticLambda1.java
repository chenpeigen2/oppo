package com.oplus.systemui.keyguard.oneshot;

import com.oplus.systemui.aod.display.AODDisplayUtil;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OneShotAnimController$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OneShotAnimController f$0;

    public /* synthetic */ OneShotAnimController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        OneShotAnimController oneShotAnimController = this.f$0;
        switch (i) {
            case 0:
                return OneShotAnimController.$r8$lambda$V34rLrDz388xDE91ksdwA5RumhY(oneShotAnimController);
            case 1:
                return AODDisplayUtil.getInstance(oneShotAnimController.context);
            default:
                return OneShotAnimController.$r8$lambda$0_br52Gum8DIOARlR0S_iYzJHV4(oneShotAnimController);
        }
    }
}
