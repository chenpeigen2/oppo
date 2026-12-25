package com.android.systemui.scene.ui.viewmodel;

import android.os.Build;
import com.android.systemui.scene.ui.viewmodel.SceneTransitionBlurViewModel;
import com.android.systemui.window.shared.model.BlurEffect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SceneTransitionBlurViewModel$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SceneTransitionBlurViewModel f$0;

    public /* synthetic */ SceneTransitionBlurViewModel$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        SceneTransitionBlurViewModel sceneTransitionBlurViewModel = this.f$0;
        BlurEffect blurEffect = (BlurEffect) obj;
        switch (i) {
            case 0:
                return SceneTransitionBlurViewModel.m6574$r8$lambda$U0DvXQwYjxOdStQbJcQEA5VNks(sceneTransitionBlurViewModel, blurEffect);
            default:
                SceneTransitionBlurViewModel.Companion companion = SceneTransitionBlurViewModel.Companion;
                blurEffect.getRadius();
                blurEffect.getScale();
                SceneTransitionBlurViewModel.Companion.getClass();
                boolean z = Build.IS_ENG;
                sceneTransitionBlurViewModel.applyBlur(blurEffect);
                return Unit.INSTANCE;
        }
    }
}
