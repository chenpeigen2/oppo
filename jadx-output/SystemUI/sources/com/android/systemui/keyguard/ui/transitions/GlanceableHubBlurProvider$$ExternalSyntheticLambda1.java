package com.android.systemui.keyguard.ui.transitions;

import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class GlanceableHubBlurProvider$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ GlanceableHubBlurProvider f$0;
    public /* synthetic */ CommunalSceneInteractor f$1;
    public /* synthetic */ BlurConfig f$2;

    public /* synthetic */ GlanceableHubBlurProvider$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                GlanceableHubBlurProvider glanceableHubBlurProvider = this.f$0;
                CommunalSceneInteractor communalSceneInteractor = this.f$1;
                BlurConfig blurConfig = this.f$2;
                boolean z = communalSceneInteractor.getEditModeState().getValue() != null;
                glanceableHubBlurProvider.wasInEditModeAtStart = z;
                if (z) {
                    blurConfig.getMinBlurRadiusPx();
                } else {
                    blurConfig.getMaxBlurRadiusPx();
                }
                break;
            default:
                GlanceableHubBlurProvider glanceableHubBlurProvider2 = this.f$0;
                CommunalSceneInteractor communalSceneInteractor2 = this.f$1;
                BlurConfig blurConfig2 = this.f$2;
                glanceableHubBlurProvider2.wasInEditModeAtStart = communalSceneInteractor2.getEditModeState().getValue() != null;
                blurConfig2.getMinBlurRadiusPx();
                break;
        }
        return Unit.INSTANCE;
    }
}
