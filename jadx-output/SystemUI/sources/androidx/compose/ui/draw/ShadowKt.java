package androidx.compose.ui.draw;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerScopeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.shadow.Shadow;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ShadowKt {
    public static final void access$resetShadow(ShadowScope shadowScope) {
        shadowScope.setRadius(0.0f);
        shadowScope.setSpread(0.0f);
        shadowScope.mo2734setOffsetk4lQ0M(Offset.Companion.m2843getZeroF1C5BW0());
        shadowScope.mo2733setColor8_81llA(Color.Companion.m3018getBlack0d7_KjU());
        shadowScope.setBrush(null);
        shadowScope.setAlpha(1.0f);
        shadowScope.mo2732setBlendModes9anfk8(BlendMode.Companion.m2966getSrcOver0nO6VwU());
    }

    public static final Modifier dropShadow(Modifier modifier, Shape shape, Shadow shadow) {
        return modifier.then(new SimpleDropShadowElement(shape, shadow));
    }

    public static final Modifier innerShadow(Modifier modifier, Shape shape, Shadow shadow) {
        return modifier.then(new SimpleInnerShadowElement(shape, shadow));
    }

    /* renamed from: shadow-s4CzXII, reason: not valid java name */
    public static final Modifier m2753shadows4CzXII(Modifier modifier, float f, Shape shape, boolean z, long j, long j2) {
        return (Dp.m4513compareTo0680j_4(f, Dp.m4514constructorimpl(0.0f)) > 0 || z) ? modifier.then(new ShadowGraphicsLayerElement(f, shape, z, j, j2)) : modifier;
    }

    /* renamed from: shadow-s4CzXII$default, reason: not valid java name */
    public static /* synthetic */ Modifier m2754shadows4CzXII$default(Modifier modifier, float f, RoundedCornerShape roundedCornerShape, long j, long j2, int i) {
        boolean z = Dp.m4513compareTo0680j_4(f, Dp.m4514constructorimpl(0.0f)) > 0;
        if ((i & 8) != 0) {
            j = GraphicsLayerScopeKt.getDefaultShadowColor();
        }
        if ((i & 16) != 0) {
            j2 = GraphicsLayerScopeKt.getDefaultShadowColor();
        }
        return m2753shadows4CzXII(modifier, f, roundedCornerShape, z, j, j2);
    }

    public static final Modifier dropShadow(Modifier modifier, Shape shape, Function1 function1) {
        return modifier.then(new BlockDropShadowElement(shape, function1));
    }

    public static final Modifier innerShadow(Modifier modifier, Shape shape, Function1 function1) {
        return modifier.then(new BlockInnerShadowElement(shape, function1));
    }
}
