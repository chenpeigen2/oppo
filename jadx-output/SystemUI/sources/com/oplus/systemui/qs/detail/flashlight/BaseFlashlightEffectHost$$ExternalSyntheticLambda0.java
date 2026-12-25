package com.oplus.systemui.qs.detail.flashlight;

import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class BaseFlashlightEffectHost$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BaseFlashlightEffectHost f$0;

    public /* synthetic */ BaseFlashlightEffectHost$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        BaseFlashlightEffectHost baseFlashlightEffectHost = this.f$0;
        COUISpringAnimation cOUISpringAnimation = (COUISpringAnimation) obj;
        switch (i) {
            case 0:
                return BaseFlashlightEffectHost.$r8$lambda$5_f2YW688vuvlVILEQADZk5ACAw(baseFlashlightEffectHost, cOUISpringAnimation);
            default:
                return BaseFlashlightEffectHost.$r8$lambda$550Uv3dh_2dJZZDSfk8AaosldTg(baseFlashlightEffectHost, cOUISpringAnimation);
        }
    }
}
