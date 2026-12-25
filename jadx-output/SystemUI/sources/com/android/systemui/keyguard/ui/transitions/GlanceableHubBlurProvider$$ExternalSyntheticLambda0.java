package com.android.systemui.keyguard.ui.transitions;

import android.util.MathUtils;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class GlanceableHubBlurProvider$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ GlanceableHubBlurProvider f$0;
    public /* synthetic */ BlurConfig f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                GlanceableHubBlurProvider glanceableHubBlurProvider = this.f$0;
                BlurConfig blurConfig = this.f$1;
                return glanceableHubBlurProvider.wasInEditModeAtStart ? Float.valueOf(blurConfig.getMinBlurRadiusPx()) : Float.valueOf(MathUtils.lerp(blurConfig.getMaxBlurRadiusPx(), blurConfig.getMinBlurRadiusPx(), ((Float) obj).floatValue()));
            default:
                GlanceableHubBlurProvider glanceableHubBlurProvider2 = this.f$0;
                BlurConfig blurConfig2 = this.f$1;
                return glanceableHubBlurProvider2.wasInEditModeAtStart ? Float.valueOf(blurConfig2.getMinBlurRadiusPx()) : Float.valueOf(MathUtils.lerp(blurConfig2.getMinBlurRadiusPx(), blurConfig2.getMaxBlurRadiusPx(), ((Float) obj).floatValue()));
        }
    }
}
