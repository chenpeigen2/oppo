package com.oplus.systemui.qs.base.seek;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class OplusQsVolumeSliderController$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQsVolumeSliderController f$0;

    public /* synthetic */ OplusQsVolumeSliderController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        OplusQsVolumeSliderController oplusQsVolumeSliderController = this.f$0;
        Boolean bool = (Boolean) obj;
        switch (i) {
            case 0:
                bool.getClass();
                if (!oplusQsVolumeSliderController.isTrackingTouch) {
                    oplusQsVolumeSliderController.handleRingModeUpdate();
                }
                return Unit.INSTANCE;
            case 1:
                bool.getClass();
                return OplusQsVolumeSliderController.$r8$lambda$cSdjCv6LVRiWcBap56UxQg8PBZ0(oplusQsVolumeSliderController);
            case 2:
                bool.getClass();
                return OplusQsVolumeSliderController.$r8$lambda$OTWQzAWeixqEQsDjsnLynzWa6I8(oplusQsVolumeSliderController);
            case 3:
                bool.getClass();
                oplusQsVolumeSliderController.updateDisableShowVolumeDialog();
                return Unit.INSTANCE;
            case 4:
                bool.getClass();
                return OplusQsVolumeSliderController.$r8$lambda$q0Ik1M1SnfRFiglUH33a3Pp0CmA(oplusQsVolumeSliderController);
            case 5:
                bool.getClass();
                return OplusQsVolumeSliderController.m10421$r8$lambda$xtQlx48mIOC1l87g2Tt7oPIo50(oplusQsVolumeSliderController);
            case 6:
                return OplusQsVolumeSliderController.$r8$lambda$yeDmbTCfbBVSK78we8JNJ7eEo4Y(oplusQsVolumeSliderController, bool.booleanValue());
            case 7:
                return OplusQsVolumeSliderController.m10419$r8$lambda$AVQYYQxl9fmosnWEdccAOdCKt8(oplusQsVolumeSliderController, bool.booleanValue());
            case 8:
                bool.getClass();
                return OplusQsVolumeSliderController.m10420$r8$lambda$kzhML79o8GwsbB3Ft3ujgkYfK4(oplusQsVolumeSliderController);
            case 9:
                bool.getClass();
                return OplusQsVolumeSliderController.$r8$lambda$cb52wq2rkvVGH0CWw5yLMBtHuL8(oplusQsVolumeSliderController);
            case 10:
                bool.getClass();
                return OplusQsVolumeSliderController.$r8$lambda$10RdfLjzZtzL2vXCOJjDui6WSM4(oplusQsVolumeSliderController);
            case 11:
                bool.getClass();
                return OplusQsVolumeSliderController.$r8$lambda$UF6NLUCAwZOFMqZMQyXThkzO0pE(oplusQsVolumeSliderController);
            case 12:
                bool.getClass();
                return OplusQsVolumeSliderController.$r8$lambda$CfX7VU2lVO33ewJc4U3xMiDq7hM(oplusQsVolumeSliderController);
            case 13:
                bool.getClass();
                return OplusQsVolumeSliderController.m10418$r8$lambda$72oGk9fMjNLp7RbvFdvKuiFLcc(oplusQsVolumeSliderController);
            case 14:
                bool.getClass();
                return OplusQsVolumeSliderController.$r8$lambda$hJwv7A_fvAxQ9LdwdXH6vqo2oqM(oplusQsVolumeSliderController);
            default:
                bool.getClass();
                return OplusQsVolumeSliderController.$r8$lambda$M7DsjjOkrO8kvUSPjjJuNdlFzpA(oplusQsVolumeSliderController);
        }
    }
}
