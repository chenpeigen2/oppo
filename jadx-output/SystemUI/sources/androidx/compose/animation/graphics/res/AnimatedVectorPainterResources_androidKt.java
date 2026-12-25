package androidx.compose.animation.graphics.res;

import androidx.compose.animation.graphics.vector.AnimatedImageVector;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.VectorPainter;
import androidx.compose.ui.graphics.vector.VectorPainterKt;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AnimatedVectorPainterResources_androidKt {
    public static final Painter rememberAnimatedVectorPainter(AnimatedImageVector animatedImageVector, boolean z, Function4 function4, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1209674880, i, -1, "androidx.compose.animation.graphics.res.rememberAnimatedVectorPainter (AnimatedVectorPainterResources.android.kt:57)");
        }
        float fM3323getDefaultWidthD9Ej5fM = animatedImageVector.getImageVector().m3323getDefaultWidthD9Ej5fM();
        float fM3322getDefaultHeightD9Ej5fM = animatedImageVector.getImageVector().m3322getDefaultHeightD9Ej5fM();
        float viewportWidth = animatedImageVector.getImageVector().getViewportWidth();
        float viewportHeight = animatedImageVector.getImageVector().getViewportHeight();
        String name = animatedImageVector.getImageVector().getName();
        long jM3325getTintColor0d7_KjU = animatedImageVector.getImageVector().m3325getTintColor0d7_KjU();
        int iM3324getTintBlendMode0nO6VwU = animatedImageVector.getImageVector().m3324getTintBlendMode0nO6VwU();
        AnimatedVectorPainterResources_androidKt$$ExternalSyntheticLambda0 animatedVectorPainterResources_androidKt$$ExternalSyntheticLambda0 = new AnimatedVectorPainterResources_androidKt$$ExternalSyntheticLambda0();
        animatedVectorPainterResources_androidKt$$ExternalSyntheticLambda0.f$0 = z;
        animatedVectorPainterResources_androidKt$$ExternalSyntheticLambda0.f$1 = animatedImageVector;
        animatedVectorPainterResources_androidKt$$ExternalSyntheticLambda0.f$2 = function4;
        VarHandle.storeStoreFence();
        VectorPainter vectorPainterM3346rememberVectorPaintervIP8VLU = VectorPainterKt.m3346rememberVectorPaintervIP8VLU(fM3323getDefaultWidthD9Ej5fM, fM3322getDefaultHeightD9Ej5fM, viewportWidth, viewportHeight, name, jM3325getTintColor0d7_KjU, iM3324getTintBlendMode0nO6VwU, true, ComposableLambdaKt.rememberComposableLambda(-1895266590, true, animatedVectorPainterResources_androidKt$$ExternalSyntheticLambda0, composer, 54), composer, 113246208, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return vectorPainterM3346rememberVectorPaintervIP8VLU;
    }

    public static final Painter rememberAnimatedVectorPainter(AnimatedImageVector animatedImageVector, boolean z, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1724527265, i, -1, "androidx.compose.animation.graphics.res.rememberAnimatedVectorPainter (AnimatedVectorPainterResources.android.kt:45)");
        }
        Painter painterRememberAnimatedVectorPainter = rememberAnimatedVectorPainter(animatedImageVector, z, ComposableSingletons$AnimatedVectorPainterResources_androidKt.INSTANCE.m112getLambda$869223072$animation_graphics(), composer, (i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i & 14) | 384);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return painterRememberAnimatedVectorPainter;
    }
}
