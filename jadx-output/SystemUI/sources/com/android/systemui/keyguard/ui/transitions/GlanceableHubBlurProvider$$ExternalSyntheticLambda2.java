package com.android.systemui.keyguard.ui.transitions;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class GlanceableHubBlurProvider$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ GlanceableHubBlurProvider f$0;
    public /* synthetic */ BlurConfig f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                GlanceableHubBlurProvider glanceableHubBlurProvider = this.f$0;
                BlurConfig blurConfig = this.f$1;
                return Float.valueOf(glanceableHubBlurProvider.wasInEditModeAtStart ? blurConfig.getMinBlurRadiusPx() : blurConfig.getMaxBlurRadiusPx());
            default:
                GlanceableHubBlurProvider glanceableHubBlurProvider2 = this.f$0;
                BlurConfig blurConfig2 = this.f$1;
                return Float.valueOf(glanceableHubBlurProvider2.wasInEditModeAtStart ? blurConfig2.getMinBlurRadiusPx() : blurConfig2.getMaxBlurRadiusPx());
        }
    }
}
