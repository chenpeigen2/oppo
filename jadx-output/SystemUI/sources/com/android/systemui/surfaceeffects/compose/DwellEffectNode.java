package com.android.systemui.surfaceeffects.compose;

import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.BrushKt;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.core.animation.Interpolator;
import com.android.systemui.surfaceeffects.core.dwellrippleeffect.AnimationConfig;
import com.android.systemui.surfaceeffects.core.dwellrippleeffect.DwellEffectConfig;
import com.android.systemui.surfaceeffects.core.dwellrippleeffect.DwellRippleShader;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DwellEffectNode extends Modifier.Node implements DrawModifierNode {
    public static final Companion Companion = new Companion();
    public long attachTimeMillis;
    private Easing easing;
    public boolean isExpanding;
    private final Function0 onAnimationFinished;
    private final MutableFloatState progress$delegate;
    private Job progressAnimatableJob;
    private final DwellRippleShader runtimeShader;
    private final ShaderBrush shaderBrush;
    private DwellEffectConfig shaderConfig;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Easing convertInterpolatorToEasing$frameworks__libs__systemui__surfaceeffects__compose__android_common__SurfaceEffectsComposeLib(Interpolator interpolator) {
            DwellEffectNode$Companion$convertInterpolatorToEasing$1 dwellEffectNode$Companion$convertInterpolatorToEasing$1 = new DwellEffectNode$Companion$convertInterpolatorToEasing$1();
            dwellEffectNode$Companion$convertInterpolatorToEasing$1.$interpolator = interpolator;
            VarHandle.storeStoreFence();
            return dwellEffectNode$Companion$convertInterpolatorToEasing$1;
        }
    }

    public DwellEffectNode(DwellEffectConfig dwellEffectConfig, boolean z, Function0 function0) {
        this.shaderConfig = dwellEffectConfig;
        this.isExpanding = z;
        this.onAnimationFinished = function0;
        DwellRippleShader dwellRippleShader = new DwellRippleShader();
        this.runtimeShader = dwellRippleShader;
        this.easing = EasingKt.getLinearEasing();
        this.shaderBrush = BrushKt.ShaderBrush(dwellRippleShader);
        this.progress$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
    }

    public static /* synthetic */ void getProgress$annotations() {
    }

    public static /* synthetic */ void getRuntimeShader$annotations() {
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(ContentDrawScope contentDrawScope) {
        this.runtimeShader.setTime(System.currentTimeMillis() - this.attachTimeMillis);
        this.runtimeShader.setProgress(getProgress());
        ShaderBrush shaderBrush = this.shaderBrush;
        float maxRadius = this.shaderConfig.getMaxRadius() * (1.0f - ((1.0f - getProgress()) * ((1.0f - getProgress()) * (1.0f - getProgress())))) * 2.0f;
        float centerX = this.shaderConfig.getCenterX();
        float centerY = this.shaderConfig.getCenterY();
        DrawScope.m3244drawCircleV9BoPsw$default(contentDrawScope, shaderBrush, maxRadius, (Float.floatToRawIntBits(centerY) & 4294967295L) | (Float.floatToRawIntBits(centerX) << 32), 0, 120);
    }

    public final Easing getEasing() {
        return this.easing;
    }

    public final Function0 getOnAnimationFinished() {
        return this.onAnimationFinished;
    }

    public final float getProgress() {
        return this.progress$delegate.getFloatValue();
    }

    public final DwellRippleShader getRuntimeShader() {
        return this.runtimeShader;
    }

    public final DwellEffectConfig getShaderConfig() {
        return this.shaderConfig;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        this.attachTimeMillis = System.currentTimeMillis();
        this.runtimeShader.applyConfig(this.shaderConfig);
        if (this.isExpanding) {
            startProgressAnimatableJob$frameworks__libs__systemui__surfaceeffects__compose__android_common__SurfaceEffectsComposeLib();
        }
    }

    public final void setEasing(Easing easing) {
        this.easing = easing;
    }

    public final void setExpanding(boolean z) {
        this.isExpanding = z;
    }

    public final void setProgress(float f) {
        ((SnapshotMutableFloatStateImpl) this.progress$delegate).setFloatValue(f);
    }

    public final void setShaderConfig(DwellEffectConfig dwellEffectConfig) {
        this.shaderConfig = dwellEffectConfig;
    }

    public final void startProgressAnimatableJob$frameworks__libs__systemui__surfaceeffects__compose__android_common__SurfaceEffectsComposeLib() {
        Job job = this.progressAnimatableJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        boolean z = this.isExpanding;
        float f = z ? 1.0f : 0.0f;
        DwellEffectConfig dwellEffectConfig = this.shaderConfig;
        AnimationConfig expandingAnimationConfig = z ? dwellEffectConfig.getExpandingAnimationConfig() : dwellEffectConfig.getRetractingAnimationConfig();
        this.progressAnimatableJob = BuildersKt.launch$default(getCoroutineScope(), null, null, new DwellEffectNode$startProgressAnimatableJob$1(this, f, expandingAnimationConfig.getDuration(), Companion.convertInterpolatorToEasing$frameworks__libs__systemui__surfaceeffects__compose__android_common__SurfaceEffectsComposeLib(expandingAnimationConfig.getInterpolator()), null), 3);
    }
}
