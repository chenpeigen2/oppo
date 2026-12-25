package com.android.systemui.keyguard.ui.transitions;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class GlanceableHubBlurProvider$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BlurConfig f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float minBlurRadiusPx;
        int i = this.$r8$classId;
        BlurConfig blurConfig = this.f$0;
        switch (i) {
            case 0:
                minBlurRadiusPx = blurConfig.getMinBlurRadiusPx();
                break;
            default:
                minBlurRadiusPx = blurConfig.getMinBlurRadiusPx();
                break;
        }
        return Float.valueOf(minBlurRadiusPx);
    }
}
