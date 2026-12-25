package androidx.compose.ui.text.platform;

import android.graphics.Paint;
import android.text.TextPaint;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.graphics.PaintingStyle;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.text.style.TextDecoration;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AndroidTextPaint extends TextPaint {
    public int backingBlendMode;
    private Paint backingComposePaint;
    private Brush brush;
    private Size brushSize;
    private DrawStyle drawStyle;
    private Color lastColor;
    private State shaderState;
    private Shadow shadow;
    private TextDecoration textDecoration;

    public AndroidTextPaint(float f) {
        super(1);
        ((TextPaint) this).density = f;
        this.textDecoration = TextDecoration.Companion.getNone();
        this.backingBlendMode = DrawScope.Companion.m3258getDefaultBlendMode0nO6VwU();
        this.shadow = Shadow.Companion.getNone();
    }

    public static /* synthetic */ void getBrush$ui_text$annotations() {
    }

    /* renamed from: getBrushSize-VsRJwc0$ui_text$annotations, reason: not valid java name */
    public static /* synthetic */ void m4370getBrushSizeVsRJwc0$ui_text$annotations() {
    }

    private final Paint getComposePaint() {
        Paint paint = this.backingComposePaint;
        if (paint != null) {
            return paint;
        }
        Paint paintAsComposePaint = AndroidPaint_androidKt.asComposePaint(this);
        this.backingComposePaint = paintAsComposePaint;
        return paintAsComposePaint;
    }

    public static /* synthetic */ void getShadow$ui_text$annotations() {
    }

    /* renamed from: getBlendMode-0nO6VwU, reason: not valid java name */
    public final int m4371getBlendMode0nO6VwU() {
        return this.backingBlendMode;
    }

    public final Brush getBrush$ui_text() {
        return this.brush;
    }

    /* renamed from: getBrushSize-VsRJwc0$ui_text, reason: not valid java name */
    public final Size m4372getBrushSizeVsRJwc0$ui_text() {
        return this.brushSize;
    }

    public final State getShaderState$ui_text() {
        return this.shaderState;
    }

    public final Shadow getShadow$ui_text() {
        return this.shadow;
    }

    /* renamed from: setBlendMode-s9anfk8, reason: not valid java name */
    public final void m4373setBlendModes9anfk8(int i) {
        if (i == this.backingBlendMode) {
            return;
        }
        getComposePaint().mo2911setBlendModes9anfk8(i);
        this.backingBlendMode = i;
    }

    public final void setBrush$ui_text(Brush brush) {
        this.brush = brush;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /* renamed from: setBrush-12SF9DM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m4374setBrush12SF9DM(androidx.compose.ui.graphics.Brush r4, long r5, float r7) {
        /*
            r3 = this;
            r0 = 0
            if (r4 != 0) goto Ld
            r3.shaderState = r0
            r3.brush = r0
            r3.brushSize = r0
            r3.setShader(r0)
            return
        Ld:
            boolean r1 = r4 instanceof androidx.compose.ui.graphics.SolidColor
            if (r1 == 0) goto L1f
            androidx.compose.ui.graphics.SolidColor r4 = (androidx.compose.ui.graphics.SolidColor) r4
            long r4 = r4.m3159getValue0d7_KjU()
            long r4 = androidx.compose.ui.text.style.TextDrawStyleKt.m4467modulateDxMtmZc(r7, r4)
            r3.m4376setColor8_81llA(r4)
            return
        L1f:
            boolean r1 = r4 instanceof androidx.compose.ui.graphics.ShaderBrush
            if (r1 == 0) goto L75
            androidx.compose.ui.graphics.Brush r1 = r3.brush
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 == 0) goto L39
            androidx.compose.ui.geometry.Size r1 = r3.brushSize
            if (r1 != 0) goto L31
            r1 = 0
            goto L37
        L31:
            long r1 = r1.packedValue
            boolean r1 = androidx.compose.ui.geometry.Size.m2872equalsimpl0(r1, r5)
        L37:
            if (r1 != 0) goto L5c
        L39:
            r1 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 == 0) goto L5c
            r3.brush = r4
            androidx.compose.ui.geometry.Size r1 = androidx.compose.ui.geometry.Size.m2871boximpl(r5)
            r3.brushSize = r1
            androidx.compose.ui.text.platform.AndroidTextPaint$$ExternalSyntheticLambda0 r1 = new androidx.compose.ui.text.platform.AndroidTextPaint$$ExternalSyntheticLambda0
            r1.<init>()
            r1.f$0 = r4
            r1.f$1 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            androidx.compose.runtime.State r4 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r1)
            r3.shaderState = r4
        L5c:
            androidx.compose.ui.graphics.Paint r4 = r3.getComposePaint()
            androidx.compose.runtime.State r5 = r3.shaderState
            if (r5 == 0) goto L6b
            java.lang.Object r5 = r5.getValue()
            android.graphics.Shader r5 = (android.graphics.Shader) r5
            goto L6c
        L6b:
            r5 = r0
        L6c:
            r4.setShader(r5)
            r3.lastColor = r0
            androidx.compose.ui.text.platform.AndroidTextPaint_androidKt.setAlpha(r3, r7)
            return
        L75:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.platform.AndroidTextPaint.m4374setBrush12SF9DM(androidx.compose.ui.graphics.Brush, long, float):void");
    }

    /* renamed from: setBrushSize-iaC8Vc4$ui_text, reason: not valid java name */
    public final void m4375setBrushSizeiaC8Vc4$ui_text(Size size) {
        this.brushSize = size;
    }

    /* renamed from: setColor-8_81llA, reason: not valid java name */
    public final void m4376setColor8_81llA(long j) {
        Color color = this.lastColor;
        if ((color == null ? false : ULong.m10838equalsimpl0(color.value, j)) || j == 16) {
            return;
        }
        this.lastColor = Color.m2994boximpl(j);
        setColor(ColorKt.m3041toArgb8_81llA(j));
        this.shaderState = null;
        this.brush = null;
        this.brushSize = null;
        setShader(null);
    }

    public final void setDrawStyle(DrawStyle drawStyle) {
        if (drawStyle == null || Intrinsics.areEqual(this.drawStyle, drawStyle)) {
            return;
        }
        this.drawStyle = drawStyle;
        if (drawStyle.equals(Fill.INSTANCE)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (!(drawStyle instanceof Stroke)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return;
        }
        getComposePaint().mo2916setStylek9PVt8s(PaintingStyle.Companion.m3113getStrokeTiuSbCo());
        Stroke stroke = (Stroke) drawStyle;
        getComposePaint().setStrokeWidth(stroke.getWidth());
        getComposePaint().setStrokeMiterLimit(stroke.getMiter());
        getComposePaint().mo2915setStrokeJoinWw9F2mQ(stroke.m3261getJoinLxFBmk8());
        getComposePaint().mo2914setStrokeCapBeK7IIE(stroke.m3260getCapKaPHkGw());
        getComposePaint().setPathEffect(stroke.getPathEffect());
    }

    public final void setShaderState$ui_text(State state) {
        this.shaderState = state;
    }

    public final void setShadow(Shadow shadow) {
        if (shadow == null || Intrinsics.areEqual(this.shadow, shadow)) {
            return;
        }
        this.shadow = shadow;
        if (shadow.equals(Shadow.Companion.getNone())) {
            clearShadowLayer();
            return;
        }
        float blurRadius = this.shadow.getBlurRadius();
        if (blurRadius == 0.0f) {
            blurRadius = Float.MIN_VALUE;
        }
        setShadowLayer(blurRadius, Float.intBitsToFloat((int) (this.shadow.m3148getOffsetF1C5BW0() >> 32)), Float.intBitsToFloat((int) (this.shadow.m3148getOffsetF1C5BW0() & 4294967295L)), ColorKt.m3041toArgb8_81llA(this.shadow.m3147getColor0d7_KjU()));
    }

    public final void setShadow$ui_text(Shadow shadow) {
        this.shadow = shadow;
    }

    public final void setTextDecoration(TextDecoration textDecoration) {
        if (textDecoration == null || Intrinsics.areEqual(this.textDecoration, textDecoration)) {
            return;
        }
        this.textDecoration = textDecoration;
        TextDecoration.Companion companion = TextDecoration.Companion;
        setUnderlineText(textDecoration.contains(companion.getUnderline()));
        setStrikeThruText(this.textDecoration.contains(companion.getLineThrough()));
    }
}
