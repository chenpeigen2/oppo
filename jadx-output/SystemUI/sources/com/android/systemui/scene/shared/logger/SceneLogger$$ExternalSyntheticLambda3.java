package com.android.systemui.scene.shared.logger;

import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class SceneLogger$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ SceneLogger f$1;

    public /* synthetic */ SceneLogger$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return SceneLogger.$r8$lambda$egKE4vPdp8ZUw2iKBu52L47hVa4((ObservableTransitionState) this.f$0, this.f$1);
            case 1:
                return SceneLogger.$r8$lambda$9dPNa9dorIYtxqdr_abBlnnQcWQ(this.f$1, (SceneInteractor.Event) this.f$0);
            case 2:
                return SceneLogger.m6573$r8$lambda$x4WeryH_FqFFZq2Q8qfV_yfvMg(this.f$1, (String) this.f$0);
            default:
                return SceneLogger.$r8$lambda$mjG1rvqZyJcGMPhQi8R7CELk1Rs((TransitionState) this.f$0, this.f$1);
        }
    }
}
