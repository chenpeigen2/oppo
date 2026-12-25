package com.oplus.systemui.seedlingservice.flashlight;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class FlashlightTip$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Integer f$0;

    public /* synthetic */ FlashlightTip$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Integer num = this.f$0;
        switch (i) {
            case 0:
                return FlashlightTip.handleOptionFromMagicKey$lambda$14(num);
            case 1:
                return FlashlightTip.handleOptionFromNormal$lambda$15(num);
            default:
                return FlashlightTip.handleOptionFromNormal$lambda$16(num);
        }
    }
}
