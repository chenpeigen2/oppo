package com.airbnb.lottie.compose;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Typeface;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.ContentScale;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieFeatureFlag;
import com.airbnb.lottie.RenderMode;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.layer.CompositionLayer;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LottieAnimationKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Rect f$0;
    public /* synthetic */ ContentScale f$1;
    public /* synthetic */ Map f$10;
    public /* synthetic */ LottieDynamicProperties f$11;
    public /* synthetic */ boolean f$12;
    public /* synthetic */ boolean f$13;
    public /* synthetic */ boolean f$14;
    public /* synthetic */ boolean f$15;
    public /* synthetic */ boolean f$16;
    public /* synthetic */ Context f$17;
    public /* synthetic */ Function0 f$18;
    public /* synthetic */ MutableState f$19;
    public /* synthetic */ Alignment f$2;
    public /* synthetic */ Matrix f$3;
    public /* synthetic */ LottieDrawable f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ RenderMode f$7;
    public /* synthetic */ AsyncUpdates f$8;
    public /* synthetic */ LottieComposition f$9;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Rect rect = this.f$0;
        ContentScale contentScale = this.f$1;
        Alignment alignment = this.f$2;
        Matrix matrix = this.f$3;
        LottieDrawable lottieDrawable = this.f$4;
        boolean z = this.f$5;
        boolean z2 = this.f$6;
        RenderMode renderMode = this.f$7;
        AsyncUpdates asyncUpdates = this.f$8;
        LottieComposition lottieComposition = this.f$9;
        Map<String, Typeface> map = this.f$10;
        LottieDynamicProperties lottieDynamicProperties = this.f$11;
        boolean z3 = this.f$12;
        boolean z4 = this.f$13;
        boolean z5 = this.f$14;
        boolean z6 = this.f$15;
        boolean z7 = this.f$16;
        Context context = this.f$17;
        Function0 function0 = this.f$18;
        MutableState mutableState = this.f$19;
        DrawScope drawScope = (DrawScope) obj;
        Canvas canvas = ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getCanvas();
        float fWidth = rect.width();
        float fHeight = rect.height();
        long jFloatToRawIntBits = (Float.floatToRawIntBits(fWidth) << 32) | (Float.floatToRawIntBits(fHeight) & 4294967295L);
        long jMo3823computeScaleFactorH7hwNQA = contentScale.mo3823computeScaleFactorH7hwNQA(jFloatToRawIntBits, drawScope.mo3230getSizeNHjbRc());
        int i = (int) (jMo3823computeScaleFactorH7hwNQA >> 32);
        long jMo2714alignKFBX0sM = alignment.mo2714alignKFBX0sM((((int) (Float.intBitsToFloat(r4) * Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)))) & 4294967295L) | (((int) (Float.intBitsToFloat(i) * Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)))) << 32), (MathKt.roundToInt(Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32))) << 32) | (MathKt.roundToInt(Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L))) & 4294967295L), drawScope.getLayoutDirection());
        matrix.reset();
        matrix.preTranslate((int) (jMo2714alignKFBX0sM >> 32), (int) (jMo2714alignKFBX0sM & 4294967295L));
        matrix.preScale(Float.intBitsToFloat(i), Float.intBitsToFloat((int) (jMo3823computeScaleFactorH7hwNQA & 4294967295L)));
        lottieDrawable.enableFeatureFlag(LottieFeatureFlag.MergePathsApi19, z);
        lottieDrawable.setSafeMode(z2);
        lottieDrawable.setRenderMode(renderMode);
        lottieDrawable.setAsyncUpdates(asyncUpdates);
        lottieDrawable.setComposition(lottieComposition);
        lottieDrawable.setFontMap(map);
        if (lottieDynamicProperties != ((LottieDynamicProperties) mutableState.getValue())) {
            LottieDynamicProperties lottieDynamicProperties2 = (LottieDynamicProperties) mutableState.getValue();
            if (lottieDynamicProperties2 != null) {
                lottieDynamicProperties2.removeFrom$external__lottie__android_common__lottie_compose(lottieDrawable);
            }
            if (lottieDynamicProperties != null) {
                lottieDynamicProperties.addTo$external__lottie__android_common__lottie_compose(lottieDrawable);
            }
            mutableState.setValue(lottieDynamicProperties);
        }
        lottieDrawable.setOutlineMasksAndMattes(z3);
        lottieDrawable.setApplyingOpacityToLayersEnabled(z4);
        lottieDrawable.setMaintainOriginalImageBounds(z5);
        lottieDrawable.setClipToCompositionBounds(z6);
        lottieDrawable.setClipTextToBoundingBox(z7);
        Marker markerForAnimationsDisabled = lottieDrawable.getMarkerForAnimationsDisabled();
        if (lottieDrawable.animationsEnabled(context) || markerForAnimationsDisabled == null) {
            lottieDrawable.setProgress(((Number) function0.invoke()).floatValue());
        } else {
            lottieDrawable.setProgress(markerForAnimationsDisabled.startFrame);
        }
        lottieDrawable.setBounds(0, 0, rect.width(), rect.height());
        android.graphics.Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(canvas);
        CompositionLayer compositionLayer = lottieDrawable.compositionLayer;
        LottieComposition lottieComposition2 = lottieDrawable.composition;
        if (compositionLayer != null && lottieComposition2 != null) {
            boolean asyncUpdatesEnabled = lottieDrawable.getAsyncUpdatesEnabled();
            if (asyncUpdatesEnabled) {
                try {
                    lottieDrawable.setProgressDrawLock.acquire();
                    if (lottieDrawable.shouldSetProgressBeforeDrawing()) {
                        lottieDrawable.setProgress(lottieDrawable.animator.getAnimatedValueAbsolute());
                    }
                } catch (InterruptedException unused) {
                    if (asyncUpdatesEnabled) {
                        lottieDrawable.setProgressDrawLock.release();
                        if (compositionLayer.getProgress() != lottieDrawable.animator.getAnimatedValueAbsolute()) {
                        }
                    }
                } catch (Throwable th) {
                    if (asyncUpdatesEnabled) {
                        lottieDrawable.setProgressDrawLock.release();
                        if (compositionLayer.getProgress() != lottieDrawable.animator.getAnimatedValueAbsolute()) {
                            ((ThreadPoolExecutor) LottieDrawable.setProgressExecutor).execute(lottieDrawable.updateProgressRunnable);
                        }
                    }
                    throw th;
                }
            }
            if (lottieDrawable.useSoftwareRendering) {
                nativeCanvas.save();
                nativeCanvas.concat(matrix);
                lottieDrawable.renderAndDrawAsBitmap(nativeCanvas, compositionLayer);
                nativeCanvas.restore();
            } else {
                compositionLayer.draw(nativeCanvas, matrix, lottieDrawable.alpha);
            }
            lottieDrawable.isDirty = false;
            if (asyncUpdatesEnabled) {
                lottieDrawable.setProgressDrawLock.release();
                if (compositionLayer.getProgress() != lottieDrawable.animator.getAnimatedValueAbsolute()) {
                    ((ThreadPoolExecutor) LottieDrawable.setProgressExecutor).execute(lottieDrawable.updateProgressRunnable);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
