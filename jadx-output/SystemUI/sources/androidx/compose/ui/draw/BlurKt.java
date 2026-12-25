package androidx.compose.ui.draw;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.RenderEffectKt;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.TileMode;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class BlurKt {
    /* renamed from: blur-1fqS-gw, reason: not valid java name */
    public static final Modifier m2735blur1fqSgw(Modifier modifier, final float f, final float f2, final Shape shape) {
        int iM3175getDecal3opZhB0;
        boolean z;
        if (shape != null) {
            iM3175getDecal3opZhB0 = TileMode.Companion.m3174getClamp3opZhB0();
            z = true;
        } else {
            iM3175getDecal3opZhB0 = TileMode.Companion.m3175getDecal3opZhB0();
            z = false;
        }
        final int i = iM3175getDecal3opZhB0;
        final boolean z2 = z;
        return ((Dp.m4513compareTo0680j_4(f, Dp.m4514constructorimpl(0.0f)) <= 0 || Dp.m4513compareTo0680j_4(f2, Dp.m4514constructorimpl(0.0f)) <= 0) && !z2) ? modifier : GraphicsLayerModifierKt.graphicsLayer(modifier, new Function1() { // from class: androidx.compose.ui.draw.BlurKt$blur$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) ((GraphicsLayerScope) obj);
                float density = reusableGraphicsLayerScope.getDensity() * f;
                float density2 = reusableGraphicsLayerScope.getDensity() * f2;
                reusableGraphicsLayerScope.setRenderEffect((density <= 0.0f || density2 <= 0.0f) ? null : RenderEffectKt.m3132BlurEffect3YTHUZs(density, density2, i));
                Shape rectangleShape = shape;
                if (rectangleShape == null) {
                    rectangleShape = RectangleShapeKt.getRectangleShape();
                }
                reusableGraphicsLayerScope.setShape(rectangleShape);
                reusableGraphicsLayerScope.setClip(z2);
                return Unit.INSTANCE;
            }
        });
    }

    /* renamed from: blur-F8QBwvs, reason: not valid java name */
    public static final Modifier m2736blurF8QBwvs(Modifier modifier, float f, Shape shape) {
        return m2735blur1fqSgw(modifier, f, f, shape);
    }
}
