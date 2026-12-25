package com.android.systemui.surfaceeffects.compose;

import android.graphics.RenderEffect;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidRenderEffect_androidKt;
import androidx.compose.ui.graphics.BrushKt;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.layer.CompositingStrategy;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.unit.IntSizeKt;
import com.android.systemui.surfaceeffects.core.turbulencenoise.TurbulenceNoiseAnimationConfig;
import com.android.systemui.surfaceeffects.core.turbulencenoise.TurbulenceNoiseShader;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TurbulenceNoiseNode extends DelegatingNode {
    private final MutableFloatState autoFadeOutProgress$delegate;
    private Job fadingAnimatableJob;
    private final MutableFloatState fadingProgress$delegate;
    public boolean isEnabled;
    public final boolean isOverlay;
    public long lastSize = (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L);
    private final Function0 onAnimationFinished;
    private Job progressAnimatableJob;
    private final MutableFloatState rawProgress$delegate;
    private final TurbulenceNoiseShader runtimeShader;
    private final ShaderBrush shaderBrush;
    private TurbulenceNoiseAnimationConfig shaderConfig;
    private final TurbulenceNoiseShader.Companion.Type shaderType;

    /* renamed from: $r8$lambda$Lu-ZcboS-cBgJ3l7snrPjFCG5QY, reason: not valid java name */
    public static Unit m6880$r8$lambda$LuZcboScBgJ3l7snrPjFCG5QY(TurbulenceNoiseNode turbulenceNoiseNode, GraphicsLayer graphicsLayer, ContentDrawScope contentDrawScope) {
        long jMo3230getSizeNHjbRc;
        if (turbulenceNoiseNode.shaderConfig.getWidth() == 0.0f || turbulenceNoiseNode.shaderConfig.getHeight() == 0.0f) {
            jMo3230getSizeNHjbRc = contentDrawScope.mo3230getSizeNHjbRc();
        } else {
            float width = turbulenceNoiseNode.shaderConfig.getWidth();
            float height = turbulenceNoiseNode.shaderConfig.getHeight();
            jMo3230getSizeNHjbRc = (Float.floatToRawIntBits(height) & 4294967295L) | (Float.floatToRawIntBits(width) << 32);
        }
        if (!Size.m2872equalsimpl0(turbulenceNoiseNode.lastSize, jMo3230getSizeNHjbRc)) {
            TurbulenceNoiseShader turbulenceNoiseShader = turbulenceNoiseNode.runtimeShader;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jMo3230getSizeNHjbRc >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (4294967295L & jMo3230getSizeNHjbRc));
            turbulenceNoiseShader.setFloatUniform("in_size", fIntBitsToFloat, fIntBitsToFloat2);
            turbulenceNoiseShader.setFloatUniform("in_aspectRatio", fIntBitsToFloat / Float.max(fIntBitsToFloat2, 0.001f));
            turbulenceNoiseNode.lastSize = jMo3230getSizeNHjbRc;
        }
        turbulenceNoiseNode.runtimeShader.setPixelDensity(contentDrawScope.getDensity());
        float rawProgress = (turbulenceNoiseNode.getRawProgress() * turbulenceNoiseNode.shaderConfig.getMaxDuration()) / 1000.0f;
        turbulenceNoiseNode.runtimeShader.setNoiseMove(turbulenceNoiseNode.shaderConfig.getNoiseOffsetX() + (turbulenceNoiseNode.shaderConfig.getNoiseMoveSpeedX() * rawProgress), turbulenceNoiseNode.shaderConfig.getNoiseOffsetY() + (turbulenceNoiseNode.shaderConfig.getNoiseMoveSpeedY() * rawProgress), turbulenceNoiseNode.shaderConfig.getNoiseOffsetZ() + (turbulenceNoiseNode.shaderConfig.getNoiseMoveSpeedZ() * rawProgress));
        turbulenceNoiseNode.runtimeShader.setOpacity(turbulenceNoiseNode.shaderConfig.getLuminosityMultiplier() * Math.min(turbulenceNoiseNode.getFadingProgress(), turbulenceNoiseNode.getAutoFadeOutProgress()));
        if (turbulenceNoiseNode.isOverlay) {
            ((LayoutNodeDrawScope) contentDrawScope).drawContent();
            DrawScope.m3252drawRectAsUm42w$default(contentDrawScope, turbulenceNoiseNode.shaderBrush, Offset.Companion.m2843getZeroF1C5BW0(), contentDrawScope.mo3230getSizeNHjbRc(), 0.0f, null, null, 0, 120);
        } else {
            TurbulenceNoiseNode$$ExternalSyntheticLambda0 turbulenceNoiseNode$$ExternalSyntheticLambda0 = new TurbulenceNoiseNode$$ExternalSyntheticLambda0(4);
            turbulenceNoiseNode$$ExternalSyntheticLambda0.f$0 = contentDrawScope;
            VarHandle.storeStoreFence();
            contentDrawScope.mo3231recordJVtK1S4(graphicsLayer, IntSizeKt.m4580toIntSizeuvyYCjk(contentDrawScope.mo3230getSizeNHjbRc()), turbulenceNoiseNode$$ExternalSyntheticLambda0);
            graphicsLayer.setRenderEffect(AndroidRenderEffect_androidKt.asComposeRenderEffect(RenderEffect.createRuntimeShaderEffect(turbulenceNoiseNode.runtimeShader, TurbulenceNoiseShader.BACKGROUND_UNIFORM)));
            graphicsLayer.m3278setCompositingStrategyWpw9cng(CompositingStrategy.Companion.m3266getOffscreenke2Ky5w());
            GraphicsLayerKt.drawLayer(contentDrawScope, graphicsLayer);
        }
        return Unit.INSTANCE;
    }

    public TurbulenceNoiseNode(TurbulenceNoiseShader.Companion.Type type, TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig, boolean z, Function0 function0) {
        this.shaderType = type;
        this.shaderConfig = turbulenceNoiseAnimationConfig;
        this.isEnabled = z;
        this.onAnimationFinished = function0;
        TurbulenceNoiseShader turbulenceNoiseShader = new TurbulenceNoiseShader(type);
        this.runtimeShader = turbulenceNoiseShader;
        this.shaderBrush = BrushKt.ShaderBrush(turbulenceNoiseShader);
        int i = 0;
        this.isOverlay = type == TurbulenceNoiseShader.Companion.Type.SIMPLEX_NOISE_SIMPLE;
        this.rawProgress$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
        this.fadingProgress$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
        this.autoFadeOutProgress$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
        TurbulenceNoiseNode$$ExternalSyntheticLambda0 turbulenceNoiseNode$$ExternalSyntheticLambda0 = new TurbulenceNoiseNode$$ExternalSyntheticLambda0(i);
        turbulenceNoiseNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        delegate(DrawModifierKt.CacheDrawModifierNode(turbulenceNoiseNode$$ExternalSyntheticLambda0));
    }

    private final float getAutoFadeOutProgress() {
        return this.autoFadeOutProgress$delegate.getFloatValue();
    }

    public static /* synthetic */ void getFadingProgress$annotations() {
    }

    public static /* synthetic */ void getRawProgress$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAutoFadeOutProgress(float f) {
        ((SnapshotMutableFloatStateImpl) this.autoFadeOutProgress$delegate).setFloatValue(f);
    }

    public final float getFadingProgress() {
        return this.fadingProgress$delegate.getFloatValue();
    }

    public final Function0 getOnAnimationFinished() {
        return this.onAnimationFinished;
    }

    public final float getRawProgress() {
        return this.rawProgress$delegate.getFloatValue();
    }

    public final TurbulenceNoiseShader getRuntimeShader$frameworks__libs__systemui__surfaceeffects__compose__android_common__SurfaceEffectsComposeLib() {
        return this.runtimeShader;
    }

    public final TurbulenceNoiseAnimationConfig getShaderConfig() {
        return this.shaderConfig;
    }

    public final TurbulenceNoiseShader.Companion.Type getShaderType() {
        return this.shaderType;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        this.runtimeShader.applyConfig(this.shaderConfig);
        if (this.isEnabled) {
            startProgressAnimatableJob$frameworks__libs__systemui__surfaceeffects__compose__android_common__SurfaceEffectsComposeLib();
            startFadingAnimatableJob$frameworks__libs__systemui__surfaceeffects__compose__android_common__SurfaceEffectsComposeLib();
        }
    }

    public final void setEnabled(boolean z) {
        this.isEnabled = z;
    }

    public final void setFadingProgress(float f) {
        ((SnapshotMutableFloatStateImpl) this.fadingProgress$delegate).setFloatValue(f);
    }

    public final void setRawProgress(float f) {
        ((SnapshotMutableFloatStateImpl) this.rawProgress$delegate).setFloatValue(f);
    }

    public final void setShaderConfig(TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig) {
        this.shaderConfig = turbulenceNoiseAnimationConfig;
    }

    public final void startFadingAnimatableJob$frameworks__libs__systemui__surfaceeffects__compose__android_common__SurfaceEffectsComposeLib() {
        Job job = this.fadingAnimatableJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.fadingAnimatableJob = BuildersKt.launch$default(getCoroutineScope(), null, null, new TurbulenceNoiseNode$startFadingAnimatableJob$1(this, null), 3);
    }

    public final void startProgressAnimatableJob$frameworks__libs__systemui__surfaceeffects__compose__android_common__SurfaceEffectsComposeLib() {
        Job job = this.progressAnimatableJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.progressAnimatableJob = BuildersKt.launch$default(getCoroutineScope(), null, null, new TurbulenceNoiseNode$startProgressAnimatableJob$1(this, null), 3);
    }
}
