package com.oplus.systemui.seedlingservice.flashlight;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class FlashlightTip$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ FlashlightTip$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean zSupportLiteLiveAlert_delegate$lambda$0;
        switch (this.$r8$classId) {
            case 0:
                zSupportLiteLiveAlert_delegate$lambda$0 = FlashlightTip.supportLiteLiveAlert_delegate$lambda$0();
                break;
            case 1:
                zSupportLiteLiveAlert_delegate$lambda$0 = FlashlightTip.supportLiveAlertEffectLight_delegate$lambda$1();
                break;
            case 2:
                return FlashlightTip.gson_delegate$lambda$2();
            case 3:
                return FlashlightTip.handleOptionFromNormal$lambda$17();
            default:
                return FlashlightTip.updateCardData$lambda$19$lambda$18();
        }
        return Boolean.valueOf(zSupportLiteLiveAlert_delegate$lambda$0);
    }
}
