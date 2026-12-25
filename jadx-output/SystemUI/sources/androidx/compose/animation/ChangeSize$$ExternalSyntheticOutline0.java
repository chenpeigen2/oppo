package androidx.compose.animation;

import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class ChangeSize$$ExternalSyntheticOutline0 {
    public static void m(ComposeUiNode.Companion companion, Composer composer, MeasurePolicy measurePolicy, Composer composer2, CompositionLocalMap compositionLocalMap) {
        Updater.m2602setimpl(composer, measurePolicy, companion.getSetMeasurePolicy());
        Updater.m2602setimpl(composer2, compositionLocalMap, companion.getSetResolvedCompositionLocals());
    }

    public static int m(float f, int i, int i2) {
        return (Float.hashCode(f) + i) * i2;
    }

    public static int m(int i, int i2, long j) {
        return (Long.hashCode(j) + i) * i2;
    }

    public static int m(int i, int i2, Function0 function0) {
        return (function0.hashCode() + i) * i2;
    }

    public static int m(int i, int i2, Function1 function1) {
        return (function1.hashCode() + i) * i2;
    }

    public static int m(int i, int i2, boolean z) {
        return (Boolean.hashCode(z) + i) * i2;
    }

    public static Object m(Composer composer, int i, Transition transition) {
        composer.startReplaceGroup(i);
        composer.endReplaceGroup();
        return transition.getCurrentState();
    }

    public static String m(StringBuilder sb, float f, char c) {
        sb.append(f);
        sb.append(c);
        return sb.toString();
    }

    public static String m(StringBuilder sb, boolean z, char c) {
        sb.append(z);
        sb.append(c);
        return sb.toString();
    }

    public static void m(long j, String str, StringBuilder sb) {
        sb.append((Object) Color.m3003toStringimpl(j));
        sb.append(str);
    }

    public static void m(CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1, long j) {
        canvasDrawScope$drawContext$1.getCanvas().restore();
        canvasDrawScope$drawContext$1.mo3236setSizeuvyYCjk(j);
    }

    public static float m(float f, float f2, float f3, float f4) {
        return ((f - f2) / f3) + f4;
    }

    public static boolean m(Composer composer) {
        composer.endReplaceGroup();
        composer.endNode();
        return ComposerKt.isTraceInProgress();
    }
}
