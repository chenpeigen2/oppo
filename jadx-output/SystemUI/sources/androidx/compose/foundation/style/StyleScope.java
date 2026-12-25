package androidx.compose.foundation.style;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalAccessorScope;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.shadow.Shadow;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpRect;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface StyleScope extends CompositionLocalAccessorScope, Density {
    void animate(AnimationSpec animationSpec, AnimationSpec animationSpec2, Style style);

    void animate(AnimationSpec animationSpec, Style style);

    void animate(Style style);

    void background(Brush brush);

    /* renamed from: border-D5KLDUw */
    void mo641borderD5KLDUw(float f, Brush brush);

    void borderBrush(Brush brush);

    void contentBrush(Brush brush);

    void dropShadow(Shadow shadow);

    void dropShadow(Shadow... shadowArr);

    void fontFamily(FontFamily fontFamily);

    void fontWeight(FontWeight fontWeight);

    void foreground(Brush brush);

    @Override // androidx.compose.runtime.CompositionLocalAccessorScope
    /* synthetic */ Object getCurrentValue(CompositionLocal compositionLocal);

    /* synthetic */ float getDensity();

    /* synthetic */ float getFontScale();

    StyleState getState();

    void innerShadow(Shadow shadow);

    void innerShadow(Shadow... shadowArr);

    void shape(Shape shape);

    <T> void state(StyleStateKey styleStateKey, Style style, Function2 function2);

    void textDecoration(TextDecoration textDecoration);

    void textIndent(TextIndent textIndent);

    void textStyle(TextStyle textStyle);

    /* bridge */ /* synthetic */ default Rect toRect(DpRect dpRect) {
        return super.toRect(dpRect);
    }
}
