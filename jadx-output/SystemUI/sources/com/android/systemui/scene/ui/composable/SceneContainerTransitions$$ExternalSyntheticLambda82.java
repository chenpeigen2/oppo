package com.android.systemui.scene.ui.composable;

import com.android.systemui.qs.panels.ui.viewmodel.AnimateQsTilesViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SceneContainerTransitions$$ExternalSyntheticLambda82 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AnimateQsTilesViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean animateQsTiles;
        int i = this.$r8$classId;
        AnimateQsTilesViewModel animateQsTilesViewModel = this.f$0;
        switch (i) {
            case 0:
                animateQsTiles = animateQsTilesViewModel.getAnimateQsTiles();
                break;
            default:
                animateQsTiles = animateQsTilesViewModel.getAnimateQsTiles();
                break;
        }
        return Boolean.valueOf(animateQsTiles);
    }
}
