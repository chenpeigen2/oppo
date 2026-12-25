package androidx.compose.animation.graphics.res;

import androidx.collection.MutableScatterMap;
import androidx.collection.ScatterMapKt;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.graphics.vector.AnimatedImageVector;
import androidx.compose.animation.graphics.vector.AnimatedVectorTarget;
import androidx.compose.animation.graphics.vector.StateVectorConfig;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AnimatedVectorPainterResources_androidKt$$ExternalSyntheticLambda0 implements Function4 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ AnimatedImageVector f$1;
    public /* synthetic */ Function4 f$2;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean z = this.f$0;
        AnimatedImageVector animatedImageVector = this.f$1;
        Function4 function4 = this.f$2;
        ((Float) obj).getClass();
        ((Float) obj2).getClass();
        Composer composer = (Composer) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        if (composer.shouldExecute((iIntValue & 129) != 128, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1895266590, iIntValue, -1, "androidx.compose.animation.graphics.res.rememberAnimatedVectorPainter.<anonymous> (AnimatedVectorPainterResources.android.kt:68)");
            }
            Transition transitionUpdateTransition = TransitionKt.updateTransition(Boolean.valueOf(z), animatedImageVector.getImageVector().getName(), composer, 0, 0);
            MutableScatterMap mutableScatterMapMutableScatterMapOf = ScatterMapKt.mutableScatterMapOf();
            composer.startReplaceGroup(-285052463);
            List<AnimatedVectorTarget> targets$animation_graphics = animatedImageVector.getTargets$animation_graphics();
            int size = targets$animation_graphics.size();
            for (int i = 0; i < size; i++) {
                AnimatedVectorTarget animatedVectorTarget = targets$animation_graphics.get(i);
                StateVectorConfig stateVectorConfigCreateVectorConfig = animatedVectorTarget.getAnimator().createVectorConfig(transitionUpdateTransition, animatedImageVector.getTotalDuration(), composer, 0);
                StateVectorConfig stateVectorConfig = (StateVectorConfig) mutableScatterMapMutableScatterMapOf.get(animatedVectorTarget.getName());
                if (stateVectorConfig != null) {
                    stateVectorConfig.merge(stateVectorConfigCreateVectorConfig);
                } else {
                    mutableScatterMapMutableScatterMapOf.set(animatedVectorTarget.getName(), stateVectorConfigCreateVectorConfig);
                }
            }
            composer.endReplaceGroup();
            function4.invoke(animatedImageVector.getImageVector().getRoot(), mutableScatterMapMutableScatterMapOf.asMap(), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
