package androidx.compose.ui.text.style;

import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.graphics.SolidColor;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface TextForegroundStyle {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final TextForegroundStyle from(Brush brush, float f) {
            if (brush == null) {
                return Unspecified.INSTANCE;
            }
            if (brush instanceof SolidColor) {
                return m4468from8_81llA(TextDrawStyleKt.m4467modulateDxMtmZc(f, ((SolidColor) brush).m3159getValue0d7_KjU()));
            }
            if (brush instanceof ShaderBrush) {
                return new BrushStyle((ShaderBrush) brush, f);
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }

        /* renamed from: from-8_81llA, reason: not valid java name */
        public final TextForegroundStyle m4468from8_81llA(long j) {
            return j != 16 ? new ColorStyle(j) : Unspecified.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Unspecified implements TextForegroundStyle {
        public static final Unspecified INSTANCE = new Unspecified();

        @Override // androidx.compose.ui.text.style.TextForegroundStyle
        public float getAlpha() {
            return Float.NaN;
        }

        @Override // androidx.compose.ui.text.style.TextForegroundStyle
        public Brush getBrush() {
            return null;
        }

        @Override // androidx.compose.ui.text.style.TextForegroundStyle
        /* renamed from: getColor-0d7_KjU */
        public long mo4398getColor0d7_KjU() {
            return Color.Companion.m3028getUnspecified0d7_KjU();
        }

        @Override // androidx.compose.ui.text.style.TextForegroundStyle
        public /* bridge */ /* synthetic */ TextForegroundStyle merge(TextForegroundStyle textForegroundStyle) {
            return super.merge(textForegroundStyle);
        }

        @Override // androidx.compose.ui.text.style.TextForegroundStyle
        public /* bridge */ /* synthetic */ TextForegroundStyle takeOrElse(Function0 function0) {
            return super.takeOrElse(function0);
        }
    }

    float getAlpha();

    Brush getBrush();

    /* renamed from: getColor-0d7_KjU */
    long mo4398getColor0d7_KjU();

    default TextForegroundStyle merge(TextForegroundStyle textForegroundStyle) {
        boolean z = textForegroundStyle instanceof BrushStyle;
        if (z && (this instanceof BrushStyle)) {
            BrushStyle brushStyle = (BrushStyle) textForegroundStyle;
            ShaderBrush value = brushStyle.getValue();
            float alpha = brushStyle.getAlpha();
            BrushStyle brushStyle2 = (BrushStyle) this;
            if (Float.isNaN(alpha)) {
                alpha = brushStyle2.getAlpha();
            }
            return new BrushStyle(value, alpha);
        }
        if (z && !(this instanceof BrushStyle)) {
            return textForegroundStyle;
        }
        if (!z && (this instanceof BrushStyle)) {
            return this;
        }
        TextForegroundStyle$$ExternalSyntheticLambda0 textForegroundStyle$$ExternalSyntheticLambda0 = new TextForegroundStyle$$ExternalSyntheticLambda0();
        textForegroundStyle$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return textForegroundStyle.takeOrElse(textForegroundStyle$$ExternalSyntheticLambda0);
    }

    default TextForegroundStyle takeOrElse(Function0 function0) {
        return !equals(Unspecified.INSTANCE) ? this : (TextForegroundStyle) function0.invoke();
    }
}
