package com.oplus.systemui.qs.detail.flashlight;

import android.os.Trace;
import android.view.View;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.systemui.qs.detail.flashlight.ProgressRenderMode;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class BaseFlashlightEffectHost implements FlashlightEffectHost {
    public static final Companion Companion = new Companion();
    private static final String TAG = "FlashlightEffectHost";
    private COUISpringAnimation horizontalSpring;
    private FlashlightEffectRenderer renderer;
    private COUISpringAnimation verticalSpring;
    private final FloatValueHolder horizontalHolder = new FloatValueHolder();
    private final FloatValueHolder verticalHolder = new FloatValueHolder();
    public float lastSpringBounce = Float.NaN;
    public float lastSpringResponse = Float.NaN;
    private final COUISpringForce horizontalSpringForce = new COUISpringForce();
    private final COUISpringForce verticalSpringForce = new COUISpringForce();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static Unit $r8$lambda$550Uv3dh_2dJZZDSfk8AaosldTg(BaseFlashlightEffectHost baseFlashlightEffectHost, COUISpringAnimation cOUISpringAnimation) {
        baseFlashlightEffectHost.verticalSpring = cOUISpringAnimation;
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$5_f2YW688vuvlVILEQADZk5ACAw(BaseFlashlightEffectHost baseFlashlightEffectHost, COUISpringAnimation cOUISpringAnimation) {
        baseFlashlightEffectHost.horizontalSpring = cOUISpringAnimation;
        return Unit.INSTANCE;
    }

    public static final void access$dispatchSpringProgress(BaseFlashlightEffectHost baseFlashlightEffectHost) {
        FlashlightEffectRenderer flashlightEffectRenderer = baseFlashlightEffectHost.renderer;
        if (flashlightEffectRenderer != null) {
            flashlightEffectRenderer.updateProgress(baseFlashlightEffectHost.horizontalHolder.getValue(), baseFlashlightEffectHost.verticalHolder.getValue());
        }
    }

    public final void animateToTarget(COUISpringAnimation cOUISpringAnimation, FloatValueHolder floatValueHolder, COUISpringForce cOUISpringForce, float f, Function1 function1) {
        if (Math.abs(floatValueHolder.getValue() - f) >= 1.0E-4f || (cOUISpringAnimation != null && cOUISpringAnimation.mRunning)) {
            if (cOUISpringAnimation == null) {
                cOUISpringAnimation = new COUISpringAnimation(floatValueHolder);
                cOUISpringAnimation.setMinimumVisibleChange(0.001f);
                cOUISpringAnimation.setSpring(cOUISpringForce);
                BaseFlashlightEffectHost$createProgressSpring$1$1 baseFlashlightEffectHost$createProgressSpring$1$1 = new BaseFlashlightEffectHost$createProgressSpring$1$1();
                baseFlashlightEffectHost$createProgressSpring$1$1.this$0 = this;
                VarHandle.storeStoreFence();
                cOUISpringAnimation.addUpdateListener(baseFlashlightEffectHost$createProgressSpring$1$1);
                cOUISpringAnimation.addEndListener(BaseFlashlightEffectHost$createProgressSpring$1$2.INSTANCE);
                function1.invoke(cOUISpringAnimation);
            }
            if (!cOUISpringAnimation.mRunning) {
                cOUISpringAnimation.setStartValue(floatValueHolder.getValue());
            }
            cOUISpringAnimation.animateToFinalPosition(f);
        }
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.FlashlightEffectHost
    public final void attach(View view) {
        prepareRoot(view);
        FlashlightEffectRenderer flashlightEffectRendererCreateRenderer = createRenderer(view);
        this.renderer = flashlightEffectRendererCreateRenderer;
        COUISpringAnimation cOUISpringAnimation = this.horizontalSpring;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        COUISpringAnimation cOUISpringAnimation2 = this.verticalSpring;
        if (cOUISpringAnimation2 != null) {
            cOUISpringAnimation2.cancel();
        }
        this.horizontalHolder.setValue(0.0f);
        this.verticalHolder.setValue(0.0f);
        flashlightEffectRendererCreateRenderer.attach();
    }

    public abstract FlashlightEffectRenderer createRenderer(View view);

    public void prepareRoot(View view) {
    }

    public final void release() {
        FlashlightEffectRenderer flashlightEffectRenderer = this.renderer;
        if (flashlightEffectRenderer != null) {
            flashlightEffectRenderer.release();
        }
        this.renderer = null;
        COUISpringAnimation cOUISpringAnimation = this.horizontalSpring;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        COUISpringAnimation cOUISpringAnimation2 = this.verticalSpring;
        if (cOUISpringAnimation2 != null) {
            cOUISpringAnimation2.cancel();
        }
        this.horizontalHolder.setValue(0.0f);
        this.verticalHolder.setValue(0.0f);
    }

    @Override // com.oplus.systemui.qs.detail.flashlight.FlashlightEffectHost
    public final void updateProgress(float f, float f2, ProgressRenderMode progressRenderMode) {
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        float fCoerceIn2 = RangesKt___RangesKt.coerceIn(f2, 0.0f, 1.0f);
        int i = 0;
        int i2 = 1;
        boolean z = fCoerceIn2 == 0.05f || this.verticalHolder.getValue() == 0.05f;
        if (z) {
            Trace.beginSection("FlashlightEffectHost#updateProgress");
        }
        if (Intrinsics.areEqual(progressRenderMode, ProgressRenderMode.Immediate.INSTANCE)) {
            COUISpringAnimation cOUISpringAnimation = this.horizontalSpring;
            if (cOUISpringAnimation != null) {
                cOUISpringAnimation.cancel();
            }
            COUISpringAnimation cOUISpringAnimation2 = this.verticalSpring;
            if (cOUISpringAnimation2 != null) {
                cOUISpringAnimation2.cancel();
            }
            this.horizontalHolder.setValue(fCoerceIn);
            this.verticalHolder.setValue(fCoerceIn2);
            FlashlightEffectRenderer flashlightEffectRenderer = this.renderer;
            if (flashlightEffectRenderer != null) {
                flashlightEffectRenderer.updateProgress(fCoerceIn, fCoerceIn2);
            }
        } else {
            if (!(progressRenderMode instanceof ProgressRenderMode.Animated)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            ProgressRenderMode.Animated animated = (ProgressRenderMode.Animated) progressRenderMode;
            float bounce = animated.getBounce();
            float response = animated.getResponse();
            if (this.lastSpringBounce != bounce || this.lastSpringResponse != response) {
                this.horizontalSpringForce.setBounce(bounce).setResponse(response);
                this.verticalSpringForce.setBounce(bounce).setResponse(response);
                this.lastSpringBounce = bounce;
                this.lastSpringResponse = response;
            }
            COUISpringAnimation cOUISpringAnimation3 = this.horizontalSpring;
            FloatValueHolder floatValueHolder = this.horizontalHolder;
            COUISpringForce cOUISpringForce = this.horizontalSpringForce;
            BaseFlashlightEffectHost$$ExternalSyntheticLambda0 baseFlashlightEffectHost$$ExternalSyntheticLambda0 = new BaseFlashlightEffectHost$$ExternalSyntheticLambda0(i);
            baseFlashlightEffectHost$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            animateToTarget(cOUISpringAnimation3, floatValueHolder, cOUISpringForce, fCoerceIn, baseFlashlightEffectHost$$ExternalSyntheticLambda0);
            COUISpringAnimation cOUISpringAnimation4 = this.verticalSpring;
            FloatValueHolder floatValueHolder2 = this.verticalHolder;
            COUISpringForce cOUISpringForce2 = this.verticalSpringForce;
            BaseFlashlightEffectHost$$ExternalSyntheticLambda0 baseFlashlightEffectHost$$ExternalSyntheticLambda02 = new BaseFlashlightEffectHost$$ExternalSyntheticLambda0(i2);
            baseFlashlightEffectHost$$ExternalSyntheticLambda02.f$0 = this;
            VarHandle.storeStoreFence();
            animateToTarget(cOUISpringAnimation4, floatValueHolder2, cOUISpringForce2, fCoerceIn2, baseFlashlightEffectHost$$ExternalSyntheticLambda02);
        }
        if (z) {
            Trace.endSection();
        }
    }
}
