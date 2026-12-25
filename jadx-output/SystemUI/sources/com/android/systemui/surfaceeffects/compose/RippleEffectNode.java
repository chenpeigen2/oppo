package com.android.systemui.surfaceeffects.compose;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.BrushKt;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import com.android.systemui.surfaceeffects.core.ripple.RippleAnimationConfig;
import com.android.systemui.surfaceeffects.core.ripple.RippleShader;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RippleEffectNode extends Modifier.Node implements DrawModifierNode {
    public boolean isEnabled;
    private final Function0 onAnimationFinished;
    private Job progressAnimatableJob;
    private final MutableFloatState rawProgress$delegate;
    private final RippleShader runtimeShader;
    private final ShaderBrush shaderBrush;
    private RippleAnimationConfig shaderConfig;
    private final RippleShader.RippleShape shaderType;

    public RippleEffectNode(RippleAnimationConfig rippleAnimationConfig, boolean z, Function0 function0) {
        this.shaderConfig = rippleAnimationConfig;
        this.isEnabled = z;
        this.onAnimationFinished = function0;
        this.shaderType = rippleAnimationConfig.getRippleShape();
        RippleShader rippleShader = new RippleShader(this.shaderConfig.getRippleShape());
        this.runtimeShader = rippleShader;
        this.shaderBrush = BrushKt.ShaderBrush(rippleShader);
        this.rawProgress$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
    }

    public static /* synthetic */ void getRawProgress$annotations() {
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(ContentDrawScope contentDrawScope) {
        long jMo3230getSizeNHjbRc = (this.shaderConfig.getMaxWidth() == 0.0f || this.shaderConfig.getMaxHeight() == 0.0f) ? contentDrawScope.mo3230getSizeNHjbRc() : (Float.floatToRawIntBits(this.shaderConfig.getMaxWidth()) << 32) | (Float.floatToRawIntBits(this.shaderConfig.getMaxHeight()) & 4294967295L);
        float fMaxOf = ComparisonsKt___ComparisonsJvmKt.maxOf(this.shaderConfig.getCenterX(), this.shaderConfig.getCenterY(), Float.intBitsToFloat((int) (jMo3230getSizeNHjbRc >> 32)) - this.shaderConfig.getCenterX(), Float.intBitsToFloat((int) (4294967295L & jMo3230getSizeNHjbRc)) - this.shaderConfig.getCenterY()) * 2.0f;
        this.runtimeShader.getRippleSize().setMaxSize(fMaxOf, fMaxOf);
        this.runtimeShader.setTime(getRawProgress() * this.shaderConfig.getDuration());
        this.runtimeShader.setPixelDensity(contentDrawScope.getDensity());
        this.runtimeShader.setRawProgress(getRawProgress());
        this.runtimeShader.setDistortionStrength(this.shaderConfig.getShouldDistort() ? 1.0f - getRawProgress() : 0.0f);
        ((LayoutNodeDrawScope) contentDrawScope).drawContent();
        DrawScope.m3252drawRectAsUm42w$default(contentDrawScope, this.shaderBrush, Offset.Companion.m2843getZeroF1C5BW0(), contentDrawScope.mo3230getSizeNHjbRc(), 0.0f, null, null, 0, 120);
    }

    public final Function0 getOnAnimationFinished() {
        return this.onAnimationFinished;
    }

    public final float getRawProgress() {
        return this.rawProgress$delegate.getFloatValue();
    }

    public final RippleShader getRuntimeShader() {
        return this.runtimeShader;
    }

    public final RippleAnimationConfig getShaderConfig() {
        return this.shaderConfig;
    }

    public final RippleShader.RippleShape getShaderType() {
        return this.shaderType;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        this.runtimeShader.applyConfig(this.shaderConfig);
        if (this.isEnabled) {
            startProgressAnimatableJob$frameworks__libs__systemui__surfaceeffects__compose__android_common__SurfaceEffectsComposeLib();
        }
    }

    public final void setEnabled(boolean z) {
        this.isEnabled = z;
    }

    public final void setRawProgress(float f) {
        ((SnapshotMutableFloatStateImpl) this.rawProgress$delegate).setFloatValue(f);
    }

    public final void setShaderConfig(RippleAnimationConfig rippleAnimationConfig) {
        this.shaderConfig = rippleAnimationConfig;
    }

    public final void startProgressAnimatableJob$frameworks__libs__systemui__surfaceeffects__compose__android_common__SurfaceEffectsComposeLib() {
        Job job = this.progressAnimatableJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        setRawProgress(0.0f);
        this.progressAnimatableJob = BuildersKt.launch$default(getCoroutineScope(), null, null, new RippleEffectNode$startProgressAnimatableJob$1(this, null), 3);
    }
}
