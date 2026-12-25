package com.android.systemui.shade.ui.composable;

import androidx.compose.animation.core.AnimationSpecKt;
import com.android.compose.animation.scene.BaseTransitionBuilder;
import com.android.compose.animation.scene.PropertyTransformationBuilder;
import com.android.compose.animation.scene.SceneTransitionsBuilder;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.systemui.shade.ui.composable.ShadeScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeScene$Companion$SplitShadeInternalScenes$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ShadeScene$Companion$SplitShadeInternalScenes$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ShadeScene.Companion.SplitShadeInternalScenes.$r8$lambda$W6vyNOgHAhOKmFw4ySUMNmeQjuM((SceneTransitionsBuilder) obj);
            case 1:
                TransitionBuilder transitionBuilder = (TransitionBuilder) obj;
                transitionBuilder.setSpec(AnimationSpecKt.tween$default(500, 0, null, 6));
                Float fValueOf = Float.valueOf(0.5f);
                BaseTransitionBuilder.fractionRange$default(transitionBuilder, fValueOf, null, null, new ShadeScene$Companion$SplitShadeInternalScenes$$ExternalSyntheticLambda0(2), 6);
                BaseTransitionBuilder.fractionRange$default(transitionBuilder, null, fValueOf, null, new ShadeScene$Companion$SplitShadeInternalScenes$$ExternalSyntheticLambda0(3), 5);
                return Unit.INSTANCE;
            case 2:
                return ShadeScene.Companion.SplitShadeInternalScenes.$r8$lambda$f2FZLyUnzncp9z1L68TaGd4phlI((PropertyTransformationBuilder) obj);
            default:
                return ShadeScene.Companion.SplitShadeInternalScenes.$r8$lambda$6Orm49QPr9BegnXPLIbRHK6gorM((PropertyTransformationBuilder) obj);
        }
    }
}
