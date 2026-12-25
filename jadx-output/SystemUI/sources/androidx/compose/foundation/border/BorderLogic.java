package androidx.compose.foundation.border;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathOperation;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.graphics.layer.CompositingStrategy;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BorderLogic {
    private Path borderPath;
    private Function0 borderWidth;
    private Function1 drawBorder;
    private Brush lastBrush;
    private Outline lastOutline;

    /* JADX WARN: Type inference failed for: r4v6, types: [T, androidx.compose.ui.graphics.AndroidPath, androidx.compose.ui.graphics.Path] */
    public static Unit $r8$lambda$1tpAVM6dUhLXLxnicNLO4xm_mFY(BorderLogic borderLogic, RoundRect roundRect, Ref$FloatRef ref$FloatRef, Ref$ObjectRef ref$ObjectRef, Path path, Brush brush, DrawScope drawScope) {
        Function0 function0 = borderLogic.borderWidth;
        function0.getClass();
        float fFloatValue = ((Number) function0.invoke()).floatValue();
        if (fFloatValue < 0.0f) {
            fFloatValue = 0.0f;
        }
        boolean z = 2.0f * fFloatValue > RoundRectKt.getMinDimension(roundRect);
        if (ref$FloatRef.element != fFloatValue) {
            ?? r4 = (AndroidPath) path;
            r4.reset();
            r4.addRoundRect(roundRect, Path.Direction.CounterClockwise);
            if (!z) {
                Path Path = AndroidPath_androidKt.Path();
                Path.addRoundRect(new RoundRect(roundRect.getLeft() + fFloatValue, roundRect.getTop() + fFloatValue, roundRect.getRight() - fFloatValue, roundRect.getBottom() - fFloatValue, BorderLogicKt.m199shrinkKibmq7A(fFloatValue, roundRect.m2865getTopLeftCornerRadiuskKHJgLs()), BorderLogicKt.m199shrinkKibmq7A(fFloatValue, roundRect.m2866getTopRightCornerRadiuskKHJgLs()), BorderLogicKt.m199shrinkKibmq7A(fFloatValue, roundRect.m2864getBottomRightCornerRadiuskKHJgLs()), BorderLogicKt.m199shrinkKibmq7A(fFloatValue, roundRect.m2863getBottomLeftCornerRadiuskKHJgLs())), Path.Direction.CounterClockwise);
                r4.mo2925opN5in7k0(r4, Path, PathOperation.Companion.m3121getDifferenceb3I0S0c());
            }
            ref$ObjectRef.element = r4;
            ref$FloatRef.element = fFloatValue;
        }
        T t = ref$ObjectRef.element;
        t.getClass();
        DrawScope.m3250drawPathGBMwjPU$default(drawScope, (Path) t, brush, 0.0f, null, null, 0, 60);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$PNc6qhuMrJuy3vCmwLXJ4OzblQ8(BorderLogic borderLogic, Rect rect, Brush brush, DrawScope drawScope) {
        long jFloatToRawIntBits;
        long jFloatToRawIntBits2;
        Function0 function0 = borderLogic.borderWidth;
        function0.getClass();
        float fFloatValue = ((Number) function0.invoke()).floatValue();
        float f = fFloatValue < 0.0f ? 0.0f : fFloatValue;
        boolean z = f * 2.0f > rect.getMinDimension();
        if (z) {
            jFloatToRawIntBits = rect.m2856getTopLeftF1C5BW0();
        } else {
            float left = rect.getLeft() + (f / 2.0f);
            jFloatToRawIntBits = (Float.floatToRawIntBits(rect.getTop() + r0) & 4294967295L) | (Float.floatToRawIntBits(left) << 32);
        }
        long j = jFloatToRawIntBits;
        if (z) {
            jFloatToRawIntBits2 = rect.m2854getSizeNHjbRc();
        } else {
            float right = (rect.getRight() - rect.getLeft()) - f;
            jFloatToRawIntBits2 = (4294967295L & Float.floatToRawIntBits((rect.getBottom() - rect.getTop()) - f)) | (Float.floatToRawIntBits(right) << 32);
        }
        DrawScope.m3252drawRectAsUm42w$default(drawScope, brush, j, jFloatToRawIntBits2, 0.0f, z ? Fill.INSTANCE : new Stroke(f, 0.0f, 0, 0, null, 30), null, 0, 104);
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$qUMxt5IQIyUK4XPS-2CthU-wfCI, reason: not valid java name */
    public static Unit m197$r8$lambda$qUMxt5IQIyUK4XPS2CthUwfCI(BorderLogic borderLogic, float f, Outline.Generic generic, Brush brush, Function0 function0, Rect rect, long j, AndroidPath androidPath, DrawScope drawScope) {
        Function0 function02 = borderLogic.borderWidth;
        function02.getClass();
        float fFloatValue = ((Number) function02.invoke()).floatValue();
        if (fFloatValue < 0.0f) {
            fFloatValue = 0.0f;
        }
        if (2.0f * fFloatValue > f) {
            DrawScope.m3250drawPathGBMwjPU$default(drawScope, generic.getPath(), brush, 0.0f, null, null, 0, 60);
        } else {
            GraphicsLayer graphicsLayer = (GraphicsLayer) function0.invoke();
            graphicsLayer.m3278setCompositingStrategyWpw9cng(CompositingStrategy.Companion.m3266getOffscreenke2Ky5w());
            float left = rect.getLeft();
            float top = rect.getTop();
            ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getTransform()).translate(left, top);
            try {
                BorderLogic$$ExternalSyntheticLambda4 borderLogic$$ExternalSyntheticLambda4 = new BorderLogic$$ExternalSyntheticLambda4();
                borderLogic$$ExternalSyntheticLambda4.f$0 = rect;
                borderLogic$$ExternalSyntheticLambda4.f$1 = generic;
                borderLogic$$ExternalSyntheticLambda4.f$2 = brush;
                borderLogic$$ExternalSyntheticLambda4.f$3 = fFloatValue;
                borderLogic$$ExternalSyntheticLambda4.f$4 = androidPath;
                VarHandle.storeStoreFence();
                drawScope.mo3231recordJVtK1S4(graphicsLayer, j, borderLogic$$ExternalSyntheticLambda4);
                GraphicsLayerKt.drawLayer(drawScope, graphicsLayer);
            } finally {
                ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getTransform()).translate(-left, -top);
            }
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$xWvpZ_YHiKXh0bg0G4ntdxqeTWw(BorderLogic borderLogic, RoundRect roundRect, Brush brush, DrawScope drawScope) {
        Function0 function0 = borderLogic.borderWidth;
        function0.getClass();
        float fFloatValue = ((Number) function0.invoke()).floatValue();
        float f = fFloatValue < 0.0f ? 0.0f : fFloatValue;
        float f2 = f / 2.0f;
        boolean z = 2.0f * f > RoundRectKt.getMinDimension(roundRect);
        long jM2865getTopLeftCornerRadiuskKHJgLs = roundRect.m2865getTopLeftCornerRadiuskKHJgLs();
        Stroke stroke = new Stroke(f, 0.0f, 0, 0, null, 30);
        if (z) {
            DrawScope.m3254drawRoundRectZuiqVtQ$default(drawScope, brush, (Float.floatToRawIntBits(roundRect.getLeft()) << 32) | (Float.floatToRawIntBits(roundRect.getTop()) & 4294967295L), (Float.floatToRawIntBits(roundRect.getWidth()) << 32) | (Float.floatToRawIntBits(roundRect.getHeight()) & 4294967295L), jM2865getTopLeftCornerRadiuskKHJgLs, 0.0f, null, null, 0, 240);
        } else if (Float.intBitsToFloat((int) (jM2865getTopLeftCornerRadiuskKHJgLs >> 32)) < f2) {
            float left = roundRect.getLeft() + f;
            float top = roundRect.getTop() + f;
            float right = roundRect.getRight() - f;
            float bottom = roundRect.getBottom() - f;
            int iM2992getDifferencertfAjoo = ClipOp.Companion.m2992getDifferencertfAjoo();
            CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) drawScope.getDrawContext();
            long jMo3235getSizeNHjbRc = canvasDrawScope$drawContext$1.mo3235getSizeNHjbRc();
            canvasDrawScope$drawContext$1.getCanvas().save();
            try {
                ((CanvasDrawScopeKt$asDrawTransform$1) canvasDrawScope$drawContext$1.getTransform()).m3238clipRectN_I0leg(left, top, right, bottom, iM2992getDifferencertfAjoo);
                DrawScope.m3254drawRoundRectZuiqVtQ$default(drawScope, brush, (Float.floatToRawIntBits(roundRect.getLeft()) << 32) | (Float.floatToRawIntBits(roundRect.getTop()) & 4294967295L), (Float.floatToRawIntBits(roundRect.getWidth()) << 32) | (4294967295L & Float.floatToRawIntBits(roundRect.getHeight())), jM2865getTopLeftCornerRadiuskKHJgLs, 0.0f, null, null, 0, 240);
            } finally {
                ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
            }
        } else {
            DrawScope.m3254drawRoundRectZuiqVtQ$default(drawScope, brush, (Float.floatToRawIntBits(roundRect.getLeft() + f2) << 32) | (Float.floatToRawIntBits(roundRect.getTop() + f2) & 4294967295L), (Float.floatToRawIntBits(roundRect.getWidth() - f) << 32) | (Float.floatToRawIntBits(roundRect.getHeight() - f) & 4294967295L), BorderLogicKt.m199shrinkKibmq7A(f2, jM2865getTopLeftCornerRadiuskKHJgLs), 0.0f, stroke, null, 0, 208);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: drawBorder-2gY9BTk$foundation, reason: not valid java name */
    public final void m198drawBorder2gY9BTk$foundation(DrawScope drawScope, Function0 function0, Brush brush, Function0 function02, Outline outline, long j) {
        BorderLogic$$ExternalSyntheticLambda0 borderLogic$$ExternalSyntheticLambda0;
        this.borderWidth = function0;
        if (!Intrinsics.areEqual(brush, this.lastBrush) || !Intrinsics.areEqual(outline, this.lastOutline) || this.drawBorder == null) {
            this.lastBrush = brush;
            this.lastOutline = outline;
            if (outline instanceof Outline.Generic) {
                Outline.Generic generic = (Outline.Generic) outline;
                Rect bounds = generic.getPath().getBounds();
                float minDimension = bounds.getMinDimension();
                Path Path = this.borderPath;
                if (Path == null) {
                    Path = AndroidPath_androidKt.Path();
                    this.borderPath = Path;
                }
                AndroidPath androidPath = (AndroidPath) Path;
                androidPath.reset();
                androidPath.addRect(bounds, Path.Direction.CounterClockwise);
                androidPath.mo2925opN5in7k0(androidPath, generic.getPath(), PathOperation.Companion.m3121getDifferenceb3I0S0c());
                long jCeil = (((int) Math.ceil(bounds.getBottom() - bounds.getTop())) & 4294967295L) | (((int) Math.ceil(bounds.getRight() - bounds.getLeft())) << 32);
                BorderLogic$$ExternalSyntheticLambda3 borderLogic$$ExternalSyntheticLambda3 = new BorderLogic$$ExternalSyntheticLambda3();
                borderLogic$$ExternalSyntheticLambda3.f$0 = this;
                borderLogic$$ExternalSyntheticLambda3.f$1 = minDimension;
                borderLogic$$ExternalSyntheticLambda3.f$2 = generic;
                borderLogic$$ExternalSyntheticLambda3.f$3 = brush;
                borderLogic$$ExternalSyntheticLambda3.f$4 = function02;
                borderLogic$$ExternalSyntheticLambda3.f$5 = bounds;
                borderLogic$$ExternalSyntheticLambda3.f$6 = jCeil;
                borderLogic$$ExternalSyntheticLambda3.f$7 = androidPath;
                VarHandle.storeStoreFence();
                borderLogic$$ExternalSyntheticLambda0 = borderLogic$$ExternalSyntheticLambda3;
            } else if (outline instanceof Outline.Rounded) {
                RoundRect roundRect = ((Outline.Rounded) outline).getRoundRect();
                if (RoundRectKt.isSimple(roundRect)) {
                    BorderLogic$$ExternalSyntheticLambda0 borderLogic$$ExternalSyntheticLambda02 = new BorderLogic$$ExternalSyntheticLambda0(0);
                    borderLogic$$ExternalSyntheticLambda02.f$0 = this;
                    borderLogic$$ExternalSyntheticLambda02.f$1 = roundRect;
                    borderLogic$$ExternalSyntheticLambda02.f$2 = brush;
                    VarHandle.storeStoreFence();
                    borderLogic$$ExternalSyntheticLambda0 = borderLogic$$ExternalSyntheticLambda02;
                } else {
                    Path Path2 = this.borderPath;
                    if (Path2 == null) {
                        Path2 = AndroidPath_androidKt.Path();
                        this.borderPath = Path2;
                    }
                    Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
                    ref$FloatRef.element = Float.NaN;
                    Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                    BorderLogic$$ExternalSyntheticLambda1 borderLogic$$ExternalSyntheticLambda1 = new BorderLogic$$ExternalSyntheticLambda1();
                    borderLogic$$ExternalSyntheticLambda1.f$0 = this;
                    borderLogic$$ExternalSyntheticLambda1.f$1 = roundRect;
                    borderLogic$$ExternalSyntheticLambda1.f$2 = ref$FloatRef;
                    borderLogic$$ExternalSyntheticLambda1.f$3 = ref$ObjectRef;
                    borderLogic$$ExternalSyntheticLambda1.f$4 = Path2;
                    borderLogic$$ExternalSyntheticLambda1.f$5 = brush;
                    VarHandle.storeStoreFence();
                    borderLogic$$ExternalSyntheticLambda0 = borderLogic$$ExternalSyntheticLambda1;
                }
            } else {
                if (!(outline instanceof Outline.Rectangle)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                Rect rect = ((Outline.Rectangle) outline).getRect();
                BorderLogic$$ExternalSyntheticLambda0 borderLogic$$ExternalSyntheticLambda03 = new BorderLogic$$ExternalSyntheticLambda0(1);
                borderLogic$$ExternalSyntheticLambda03.f$0 = this;
                borderLogic$$ExternalSyntheticLambda03.f$1 = rect;
                borderLogic$$ExternalSyntheticLambda03.f$2 = brush;
                VarHandle.storeStoreFence();
                borderLogic$$ExternalSyntheticLambda0 = borderLogic$$ExternalSyntheticLambda03;
            }
            this.drawBorder = borderLogic$$ExternalSyntheticLambda0;
        }
        if (Offset.m2831equalsimpl0(j, Offset.Companion.m2843getZeroF1C5BW0())) {
            Function1 function1 = this.drawBorder;
            function1.getClass();
            function1.invoke(drawScope);
            return;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getTransform()).translate(fIntBitsToFloat, fIntBitsToFloat2);
        try {
            Function1 function12 = this.drawBorder;
            function12.getClass();
            function12.invoke(drawScope);
        } finally {
            ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getTransform()).translate(-fIntBitsToFloat, -fIntBitsToFloat2);
        }
    }
}
