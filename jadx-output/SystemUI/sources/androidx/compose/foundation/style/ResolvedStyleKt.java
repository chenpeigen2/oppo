package androidx.compose.foundation.style;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Interpolatable;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.graphics.TransformOriginKt;
import androidx.compose.ui.graphics.shadow.Shadow;
import androidx.compose.ui.graphics.shadow.ShadowKt;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.util.MathHelpersKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ResolvedStyleKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final SpringSpec DefaultSpringSpec = AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7);
    private static final ResolvedStyle EmptyResolvedStyle = new ResolvedStyle();
    private static final Unit TextDefaultsResolvedStyle;

    static {
        StyleScopeKt.apply(new ResolvedStyle(), new ResolvedStyleKt$$ExternalSyntheticLambda0());
        TextDefaultsResolvedStyle = Unit.INSTANCE;
    }

    public static final String flagsAsString(ResolvedStyle resolvedStyle) {
        return resolvedStyleFlagsToString(resolvedStyle.flags);
    }

    public static final Unit getTextDefaultsResolvedStyle() {
        return TextDefaultsResolvedStyle;
    }

    public static final void lerp(ResolvedStyle resolvedStyle, ResolvedStyle resolvedStyle2, float f, int i, ResolvedStyle resolvedStyle3) {
        int i2 = resolvedStyle.flags | resolvedStyle2.flags;
        resolvedStyle3.flags = i2;
        int i3 = i & i2;
        if ((i3 & 8) != 0) {
            lerpOuterLayout(resolvedStyle, resolvedStyle2, f, resolvedStyle3);
        }
        if ((i3 & 1) != 0) {
            lerpInnerLayout(resolvedStyle, resolvedStyle2, f, resolvedStyle3);
        }
        if ((i3 & 2) != 0) {
            lerpDraw(resolvedStyle, resolvedStyle2, f, resolvedStyle3);
        }
        if ((i3 & 4) != 0) {
            lerpLayer(resolvedStyle, resolvedStyle2, f, resolvedStyle3);
        }
        if ((i3 & 64) != 0) {
            lerpTextDraw(resolvedStyle, resolvedStyle2, f, resolvedStyle3);
        }
        if ((i3 & 32) != 0) {
            lerpTextLayout(resolvedStyle, resolvedStyle2, f, resolvedStyle3);
        }
    }

    /* renamed from: lerp-wffgcV4, reason: not valid java name */
    public static final Brush m670lerpwffgcV4(Brush brush, long j, Brush brush2, long j2, float f) {
        if (brush == null && brush2 == null) {
            return null;
        }
        if (brush == null) {
            brush = new SolidColor(j);
        } else if (brush2 == null) {
            brush2 = new SolidColor(j2);
        }
        Object objLerp = Interpolatable.Companion.lerp(brush, brush2, f);
        if (objLerp instanceof Brush) {
            return (Brush) objLerp;
        }
        return null;
    }

    public static final Shadow[] lerpArrayShadows(Shadow[] shadowArr, Shadow[] shadowArr2, float f) {
        int iMax = Math.max(shadowArr.length, shadowArr2.length);
        Shadow[] shadowArr3 = new Shadow[iMax];
        for (int i = 0; i < iMax; i++) {
            shadowArr3[i] = null;
        }
        for (int i2 = 0; i2 < iMax; i2++) {
            shadowArr3[i2] = ShadowKt.lerp((Shadow) ArraysKt___ArraysKt.getOrNull(shadowArr, i2), (Shadow) ArraysKt___ArraysKt.getOrNull(shadowArr2, i2), f);
        }
        return shadowArr3;
    }

    public static final void lerpDraw(ResolvedStyle resolvedStyle, ResolvedStyle resolvedStyle2, float f, ResolvedStyle resolvedStyle3) {
        resolvedStyle3.setBorderWidth$foundation(MathHelpersKt.lerp(resolvedStyle.getBorderWidth$foundation(), resolvedStyle2.getBorderWidth$foundation(), f));
        resolvedStyle3.m662setBorderColor8_81llA$foundation(ColorKt.m3038lerpjxsXWHM(resolvedStyle.m647getBorderColor0d7_KjU$foundation(), resolvedStyle2.m647getBorderColor0d7_KjU$foundation(), f));
        resolvedStyle3.setBorderBrush$foundation(m670lerpwffgcV4(resolvedStyle.getBorderBrush$foundation(), resolvedStyle.m647getBorderColor0d7_KjU$foundation(), resolvedStyle2.getBorderBrush$foundation(), resolvedStyle2.m647getBorderColor0d7_KjU$foundation(), f));
        resolvedStyle3.m660setBackgroundColor8_81llA$foundation(ColorKt.m3038lerpjxsXWHM(resolvedStyle.m645getBackgroundColor0d7_KjU$foundation(), resolvedStyle2.m645getBackgroundColor0d7_KjU$foundation(), f));
        resolvedStyle3.setBackgroundBrush$foundation(m670lerpwffgcV4(resolvedStyle.getBackgroundBrush$foundation(), resolvedStyle.m645getBackgroundColor0d7_KjU$foundation(), resolvedStyle2.getBackgroundBrush$foundation(), resolvedStyle2.m645getBackgroundColor0d7_KjU$foundation(), f));
        Brush foregroundBrush$foundation = resolvedStyle.getForegroundBrush$foundation();
        Color.Companion companion = Color.Companion;
        resolvedStyle3.setForegroundBrush$foundation(m670lerpwffgcV4(foregroundBrush$foundation, companion.m3028getUnspecified0d7_KjU(), resolvedStyle2.getForegroundBrush$foundation(), companion.m3028getUnspecified0d7_KjU(), f));
        resolvedStyle3.setInnerShadow$foundation(lerpShadows(resolvedStyle.getInnerShadow$foundation(), resolvedStyle2.getInnerShadow$foundation(), f));
        resolvedStyle3.setDropShadow$foundation(lerpShadows(resolvedStyle.getDropShadow$foundation(), resolvedStyle2.getDropShadow$foundation(), f));
    }

    public static final void lerpInnerLayout(ResolvedStyle resolvedStyle, ResolvedStyle resolvedStyle2, float f, ResolvedStyle resolvedStyle3) {
        resolvedStyle3.setContentPaddingStart$foundation(MathHelpersKt.lerp(resolvedStyle.getContentPaddingStart$foundation(), resolvedStyle2.getContentPaddingStart$foundation(), f));
        resolvedStyle3.setContentPaddingEnd$foundation(MathHelpersKt.lerp(resolvedStyle.getContentPaddingEnd$foundation(), resolvedStyle2.getContentPaddingEnd$foundation(), f));
        resolvedStyle3.setContentPaddingTop$foundation(MathHelpersKt.lerp(resolvedStyle.getContentPaddingTop$foundation(), resolvedStyle2.getContentPaddingTop$foundation(), f));
        resolvedStyle3.setContentPaddingBottom$foundation(MathHelpersKt.lerp(resolvedStyle.getContentPaddingBottom$foundation(), resolvedStyle2.getContentPaddingBottom$foundation(), f));
    }

    public static final void lerpLayer(ResolvedStyle resolvedStyle, ResolvedStyle resolvedStyle2, float f, ResolvedStyle resolvedStyle3) {
        resolvedStyle3.setAlpha$foundation(MathHelpersKt.lerp(resolvedStyle.getAlpha$foundation(), resolvedStyle2.getAlpha$foundation(), f));
        resolvedStyle3.setScaleX$foundation(MathHelpersKt.lerp(resolvedStyle.getScaleX$foundation(), resolvedStyle2.getScaleX$foundation(), f));
        resolvedStyle3.setScaleY$foundation(MathHelpersKt.lerp(resolvedStyle.getScaleY$foundation(), resolvedStyle2.getScaleY$foundation(), f));
        resolvedStyle3.setTranslationX$foundation(MathHelpersKt.lerp(resolvedStyle.getTranslationX$foundation(), resolvedStyle2.getTranslationX$foundation(), f));
        resolvedStyle3.setTranslationY$foundation(MathHelpersKt.lerp(resolvedStyle.getTranslationY$foundation(), resolvedStyle2.getTranslationY$foundation(), f));
        resolvedStyle3.setRotationX$foundation(MathHelpersKt.lerp(resolvedStyle.getRotationX$foundation(), resolvedStyle2.getRotationX$foundation(), f));
        resolvedStyle3.setRotationY$foundation(MathHelpersKt.lerp(resolvedStyle.getRotationY$foundation(), resolvedStyle2.getRotationY$foundation(), f));
        resolvedStyle3.setRotationZ$foundation(MathHelpersKt.lerp(resolvedStyle.getRotationZ$foundation(), resolvedStyle2.getRotationZ$foundation(), f));
        resolvedStyle3.m669setTransformOrigin__ExYCQ$foundation(TransformOriginKt.TransformOrigin(MathHelpersKt.lerp(TransformOrigin.m3181getPivotFractionXimpl(resolvedStyle.m659getTransformOriginSzJe1aQ$foundation()), TransformOrigin.m3181getPivotFractionXimpl(resolvedStyle2.m659getTransformOriginSzJe1aQ$foundation()), f), MathHelpersKt.lerp(TransformOrigin.m3182getPivotFractionYimpl(resolvedStyle.m659getTransformOriginSzJe1aQ$foundation()), TransformOrigin.m3182getPivotFractionYimpl(resolvedStyle2.m659getTransformOriginSzJe1aQ$foundation()), f)));
        resolvedStyle3.setZIndex$foundation(MathHelpersKt.lerp(resolvedStyle.getZIndex$foundation(), resolvedStyle2.getZIndex$foundation(), f));
        Object objLerp = Interpolatable.Companion.lerp(resolvedStyle.getShape$foundation(), resolvedStyle2.getShape$foundation(), f);
        Shape rectangleShape = objLerp instanceof Shape ? (Shape) objLerp : null;
        if (rectangleShape == null) {
            rectangleShape = RectangleShapeKt.getRectangleShape();
        }
        resolvedStyle3.setShape$foundation(rectangleShape);
        resolvedStyle3.setClip$foundation(f < 0.5f ? resolvedStyle.getClip$foundation() : resolvedStyle2.getClip$foundation());
    }

    public static final void lerpOuterLayout(ResolvedStyle resolvedStyle, ResolvedStyle resolvedStyle2, float f, ResolvedStyle resolvedStyle3) {
        float externalPaddingStart$foundation = resolvedStyle.getExternalPaddingStart$foundation();
        float externalPaddingStart$foundation2 = resolvedStyle2.getExternalPaddingStart$foundation();
        boolean zIsNaN = Float.isNaN(externalPaddingStart$foundation);
        boolean zIsNaN2 = Float.isNaN(externalPaddingStart$foundation2);
        float f2 = 1.0f - f;
        float f3 = (f * externalPaddingStart$foundation2) + (f2 * externalPaddingStart$foundation);
        if (zIsNaN) {
            externalPaddingStart$foundation = externalPaddingStart$foundation2;
        } else if (!zIsNaN2) {
            externalPaddingStart$foundation = f3;
        }
        resolvedStyle3.setExternalPaddingStart$foundation(externalPaddingStart$foundation);
        float externalPaddingEnd$foundation = resolvedStyle.getExternalPaddingEnd$foundation();
        float externalPaddingEnd$foundation2 = resolvedStyle2.getExternalPaddingEnd$foundation();
        boolean zIsNaN3 = Float.isNaN(externalPaddingEnd$foundation);
        boolean zIsNaN4 = Float.isNaN(externalPaddingEnd$foundation2);
        float f4 = (f * externalPaddingEnd$foundation2) + (f2 * externalPaddingEnd$foundation);
        if (zIsNaN3) {
            externalPaddingEnd$foundation = externalPaddingEnd$foundation2;
        } else if (!zIsNaN4) {
            externalPaddingEnd$foundation = f4;
        }
        resolvedStyle3.setExternalPaddingEnd$foundation(externalPaddingEnd$foundation);
        float externalPaddingTop$foundation = resolvedStyle.getExternalPaddingTop$foundation();
        float externalPaddingTop$foundation2 = resolvedStyle2.getExternalPaddingTop$foundation();
        boolean zIsNaN5 = Float.isNaN(externalPaddingTop$foundation);
        boolean zIsNaN6 = Float.isNaN(externalPaddingTop$foundation2);
        float f5 = (f * externalPaddingTop$foundation2) + (f2 * externalPaddingTop$foundation);
        if (zIsNaN5) {
            externalPaddingTop$foundation = externalPaddingTop$foundation2;
        } else if (!zIsNaN6) {
            externalPaddingTop$foundation = f5;
        }
        resolvedStyle3.setExternalPaddingTop$foundation(externalPaddingTop$foundation);
        float externalPaddingBottom$foundation = resolvedStyle.getExternalPaddingBottom$foundation();
        float externalPaddingBottom$foundation2 = resolvedStyle2.getExternalPaddingBottom$foundation();
        boolean zIsNaN7 = Float.isNaN(externalPaddingBottom$foundation);
        boolean zIsNaN8 = Float.isNaN(externalPaddingBottom$foundation2);
        float f6 = (f * externalPaddingBottom$foundation2) + (f2 * externalPaddingBottom$foundation);
        if (zIsNaN7) {
            externalPaddingBottom$foundation = externalPaddingBottom$foundation2;
        } else if (!zIsNaN8) {
            externalPaddingBottom$foundation = f6;
        }
        resolvedStyle3.setExternalPaddingBottom$foundation(externalPaddingBottom$foundation);
        float left$foundation = resolvedStyle.getLeft$foundation();
        float left$foundation2 = resolvedStyle2.getLeft$foundation();
        boolean zIsNaN9 = Float.isNaN(left$foundation);
        boolean zIsNaN10 = Float.isNaN(left$foundation2);
        float f7 = (f * left$foundation2) + (f2 * left$foundation);
        if (zIsNaN9) {
            left$foundation = left$foundation2;
        } else if (!zIsNaN10) {
            left$foundation = f7;
        }
        resolvedStyle3.setLeft$foundation(left$foundation);
        float top$foundation = resolvedStyle.getTop$foundation();
        float top$foundation2 = resolvedStyle2.getTop$foundation();
        boolean zIsNaN11 = Float.isNaN(top$foundation);
        boolean zIsNaN12 = Float.isNaN(top$foundation2);
        float f8 = (f * top$foundation2) + (f2 * top$foundation);
        if (zIsNaN11) {
            top$foundation = top$foundation2;
        } else if (!zIsNaN12) {
            top$foundation = f8;
        }
        resolvedStyle3.setTop$foundation(top$foundation);
        float right$foundation = resolvedStyle.getRight$foundation();
        float right$foundation2 = resolvedStyle2.getRight$foundation();
        boolean zIsNaN13 = Float.isNaN(right$foundation);
        boolean zIsNaN14 = Float.isNaN(right$foundation2);
        float f9 = (f * right$foundation2) + (f2 * right$foundation);
        if (zIsNaN13) {
            right$foundation = right$foundation2;
        } else if (!zIsNaN14) {
            right$foundation = f9;
        }
        resolvedStyle3.setRight$foundation(right$foundation);
        float bottom$foundation = resolvedStyle.getBottom$foundation();
        float bottom$foundation2 = resolvedStyle2.getBottom$foundation();
        boolean zIsNaN15 = Float.isNaN(bottom$foundation);
        boolean zIsNaN16 = Float.isNaN(bottom$foundation2);
        float f10 = (f * bottom$foundation2) + (f2 * bottom$foundation);
        if (zIsNaN15) {
            bottom$foundation = bottom$foundation2;
        } else if (!zIsNaN16) {
            bottom$foundation = f10;
        }
        resolvedStyle3.setBottom$foundation(bottom$foundation);
        float width$foundation = resolvedStyle.getWidth$foundation();
        float width$foundation2 = resolvedStyle2.getWidth$foundation();
        boolean zIsNaN17 = Float.isNaN(width$foundation);
        boolean zIsNaN18 = Float.isNaN(width$foundation2);
        float f11 = (f * width$foundation2) + (f2 * width$foundation);
        if (zIsNaN17) {
            width$foundation = width$foundation2;
        } else if (!zIsNaN18) {
            width$foundation = f11;
        }
        resolvedStyle3.setWidth$foundation(width$foundation);
        float height$foundation = resolvedStyle.getHeight$foundation();
        float height$foundation2 = resolvedStyle2.getHeight$foundation();
        boolean zIsNaN19 = Float.isNaN(height$foundation);
        boolean zIsNaN20 = Float.isNaN(height$foundation2);
        float f12 = (f * height$foundation2) + (f2 * height$foundation);
        if (zIsNaN19) {
            height$foundation = height$foundation2;
        } else if (!zIsNaN20) {
            height$foundation = f12;
        }
        resolvedStyle3.setHeight$foundation(height$foundation);
        float widthFraction$foundation = resolvedStyle.getWidthFraction$foundation();
        float widthFraction$foundation2 = resolvedStyle2.getWidthFraction$foundation();
        boolean zIsNaN21 = Float.isNaN(widthFraction$foundation);
        boolean zIsNaN22 = Float.isNaN(widthFraction$foundation2);
        float f13 = (f * widthFraction$foundation2) + (f2 * widthFraction$foundation);
        if (zIsNaN21) {
            widthFraction$foundation = widthFraction$foundation2;
        } else if (!zIsNaN22) {
            widthFraction$foundation = f13;
        }
        resolvedStyle3.setWidthFraction$foundation(widthFraction$foundation);
        float heightFraction$foundation = resolvedStyle.getHeightFraction$foundation();
        float heightFraction$foundation2 = resolvedStyle2.getHeightFraction$foundation();
        boolean zIsNaN23 = Float.isNaN(heightFraction$foundation);
        boolean zIsNaN24 = Float.isNaN(heightFraction$foundation2);
        float f14 = (f * heightFraction$foundation2) + (f2 * heightFraction$foundation);
        if (zIsNaN23) {
            heightFraction$foundation = heightFraction$foundation2;
        } else if (!zIsNaN24) {
            heightFraction$foundation = f14;
        }
        resolvedStyle3.setHeightFraction$foundation(heightFraction$foundation);
        float minWidth$foundation = resolvedStyle.getMinWidth$foundation();
        float minWidth$foundation2 = resolvedStyle2.getMinWidth$foundation();
        boolean zIsNaN25 = Float.isNaN(minWidth$foundation);
        boolean zIsNaN26 = Float.isNaN(minWidth$foundation2);
        float f15 = (f * minWidth$foundation2) + (f2 * minWidth$foundation);
        if (zIsNaN25) {
            minWidth$foundation = minWidth$foundation2;
        } else if (!zIsNaN26) {
            minWidth$foundation = f15;
        }
        resolvedStyle3.setMinWidth$foundation(minWidth$foundation);
        float maxWidth$foundation = resolvedStyle.getMaxWidth$foundation();
        float maxWidth$foundation2 = resolvedStyle2.getMaxWidth$foundation();
        boolean zIsNaN27 = Float.isNaN(maxWidth$foundation);
        boolean zIsNaN28 = Float.isNaN(maxWidth$foundation2);
        float f16 = (f * maxWidth$foundation2) + (f2 * maxWidth$foundation);
        if (zIsNaN27) {
            maxWidth$foundation = maxWidth$foundation2;
        } else if (!zIsNaN28) {
            maxWidth$foundation = f16;
        }
        resolvedStyle3.setMaxWidth$foundation(maxWidth$foundation);
        float minHeight$foundation = resolvedStyle.getMinHeight$foundation();
        float minHeight$foundation2 = resolvedStyle2.getMinHeight$foundation();
        boolean zIsNaN29 = Float.isNaN(minHeight$foundation);
        boolean zIsNaN30 = Float.isNaN(minHeight$foundation2);
        float f17 = (f * minHeight$foundation2) + (f2 * minHeight$foundation);
        if (zIsNaN29) {
            minHeight$foundation = minHeight$foundation2;
        } else if (!zIsNaN30) {
            minHeight$foundation = f17;
        }
        resolvedStyle3.setMinHeight$foundation(minHeight$foundation);
        float maxHeight$foundation = resolvedStyle.getMaxHeight$foundation();
        float maxHeight$foundation2 = resolvedStyle2.getMaxHeight$foundation();
        boolean zIsNaN31 = Float.isNaN(maxHeight$foundation);
        boolean zIsNaN32 = Float.isNaN(maxHeight$foundation2);
        float f18 = (f * maxHeight$foundation2) + (f2 * maxHeight$foundation);
        if (zIsNaN31) {
            maxHeight$foundation = maxHeight$foundation2;
        } else if (!zIsNaN32) {
            maxHeight$foundation = f18;
        }
        resolvedStyle3.setMaxHeight$foundation(maxHeight$foundation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object lerpShadows(Object obj, Object obj2, float f) {
        if (obj == null && obj2 == null) {
            return null;
        }
        boolean z = obj instanceof Object[];
        boolean z2 = obj2 instanceof Object[];
        if (z || z2) {
            return lerpArrayShadows(z ? (Shadow[]) obj : new Shadow[]{obj}, z2 ? (Shadow[]) obj2 : new Shadow[]{obj2}, f);
        }
        return ShadowKt.lerp(obj instanceof Shadow ? (Shadow) obj : null, obj2 instanceof Shadow ? (Shadow) obj2 : null, f);
    }

    public static final void lerpTextDraw(ResolvedStyle resolvedStyle, ResolvedStyle resolvedStyle2, float f, ResolvedStyle resolvedStyle3) {
        resolvedStyle3.m663setContentColor8_81llA$foundation(ColorKt.m3038lerpjxsXWHM(resolvedStyle.m648getContentColor0d7_KjU$foundation(), resolvedStyle2.m648getContentColor0d7_KjU$foundation(), f));
        resolvedStyle3.setContentBrush$foundation(m670lerpwffgcV4(resolvedStyle.getContentBrush$foundation(), resolvedStyle.m648getContentColor0d7_KjU$foundation(), resolvedStyle2.getContentBrush$foundation(), resolvedStyle2.m648getContentColor0d7_KjU$foundation(), f));
    }

    public static final void lerpTextLayout(ResolvedStyle resolvedStyle, ResolvedStyle resolvedStyle2, float f, ResolvedStyle resolvedStyle3) {
        long jM649getFontSizeXSAIIZE$foundation = resolvedStyle.m649getFontSizeXSAIIZE$foundation();
        TextUnit.Companion companion = TextUnit.Companion;
        if (!((jM649getFontSizeXSAIIZE$foundation & 1095216660480L) == 0)) {
            if (!((resolvedStyle2.m649getFontSizeXSAIIZE$foundation() & 1095216660480L) == 0)) {
                resolvedStyle3.m664setFontSizeR2X_6o$foundation(TextUnitKt.m4592lerpC3pnCVY(resolvedStyle.m649getFontSizeXSAIIZE$foundation(), resolvedStyle2.m649getFontSizeXSAIIZE$foundation(), f));
            }
        }
        if (!((resolvedStyle.m656getLineHeightXSAIIZE$foundation() & 1095216660480L) == 0)) {
            if (!((resolvedStyle2.m656getLineHeightXSAIIZE$foundation() & 1095216660480L) == 0)) {
                resolvedStyle3.m668setLineHeightR2X_6o$foundation(TextUnitKt.m4592lerpC3pnCVY(resolvedStyle.m656getLineHeightXSAIIZE$foundation(), resolvedStyle2.m656getLineHeightXSAIIZE$foundation(), f));
            }
        }
        if (!((resolvedStyle.m654getLetterSpacingXSAIIZE$foundation() & 1095216660480L) == 0)) {
            if (!((1095216660480L & resolvedStyle2.m654getLetterSpacingXSAIIZE$foundation()) == 0)) {
                resolvedStyle3.m666setLetterSpacingR2X_6o$foundation(TextUnitKt.m4592lerpC3pnCVY(resolvedStyle.m654getLetterSpacingXSAIIZE$foundation(), resolvedStyle2.m654getLetterSpacingXSAIIZE$foundation(), f));
            }
        }
        resolvedStyle3.setFontFamily$foundation(f < 0.5f ? resolvedStyle.getFontFamily$foundation() : resolvedStyle2.getFontFamily$foundation());
        resolvedStyle3.setTextIndent$foundation(f < 0.5f ? resolvedStyle.getTextIndent$foundation() : resolvedStyle2.getTextIndent$foundation());
        resolvedStyle3.m661setBaselineShift4Dl_Bck$foundation(f < 0.5f ? resolvedStyle.m646getBaselineShifty9eOQZs$foundation() : resolvedStyle2.m646getBaselineShifty9eOQZs$foundation());
        resolvedStyle3.m667setLineBreakCZqVlQI$foundation(f < 0.5f ? resolvedStyle.m655getLineBreakrAG3T2k$foundation() : resolvedStyle2.m655getLineBreakrAG3T2k$foundation());
        resolvedStyle3.setTextEnums$foundation(f < 0.5f ? resolvedStyle.getTextEnums$foundation() : resolvedStyle2.getTextEnums$foundation());
        int textEnums$foundation = (resolvedStyle.getTextEnums$foundation() & 134086656) >> 17;
        int textEnums$foundation2 = (resolvedStyle2.getTextEnums$foundation() & 134086656) >> 17;
        if (textEnums$foundation <= 0 || textEnums$foundation2 <= 0) {
            return;
        }
        resolvedStyle3.setTextEnums$foundation(((((MathHelpersKt.lerp(f, textEnums$foundation, textEnums$foundation2) / 100) * 100) << 17) & 134086656) | (resolvedStyle3.getTextEnums$foundation() & (-134086657)));
    }

    public static final String resolvedStyleFlagsToString(int i) {
        StringBuilder sb = new StringBuilder();
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = true;
        if ((i & 1) != 0) {
            resolvedStyleFlagsToString$lambda$0$emit(ref$BooleanRef, sb, "InnerLayoutFlag");
        }
        if ((i & 2) != 0) {
            resolvedStyleFlagsToString$lambda$0$emit(ref$BooleanRef, sb, "DrawFlag");
        }
        if ((i & 4) != 0) {
            resolvedStyleFlagsToString$lambda$0$emit(ref$BooleanRef, sb, "LayerFlag");
        }
        if ((i & 8) != 0) {
            resolvedStyleFlagsToString$lambda$0$emit(ref$BooleanRef, sb, "OuterLayoutFlag");
        }
        if ((i & 16) != 0) {
            resolvedStyleFlagsToString$lambda$0$emit(ref$BooleanRef, sb, "AnimatedFlag");
        }
        if ((i & 32) != 0) {
            resolvedStyleFlagsToString$lambda$0$emit(ref$BooleanRef, sb, "TextLayoutFlag");
        }
        if ((i & 64) != 0) {
            resolvedStyleFlagsToString$lambda$0$emit(ref$BooleanRef, sb, "TextDrawFlag");
        }
        return sb.toString();
    }

    public static final void resolvedStyleFlagsToString$lambda$0$emit(Ref$BooleanRef ref$BooleanRef, StringBuilder sb, String str) {
        if (!ref$BooleanRef.element) {
            sb.append(", ");
        }
        ref$BooleanRef.element = false;
        sb.append(str);
    }
}
