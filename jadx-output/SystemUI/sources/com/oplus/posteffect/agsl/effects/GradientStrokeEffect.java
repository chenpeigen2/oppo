package com.oplus.posteffect.agsl.effects;

import android.graphics.RuntimeShader;
import com.oplus.posteffect.agsl.BlurDrawableShaderStrokeStringKt;
import com.oplus.posteffect.agsl.effects.IShaderEffect;
import com.oplus.posteffect.params.EdgeType;
import com.oplus.posteffect.params.GradientStrokeLineParams;
import com.oplus.posteffect.params.GradientStrokeLineParamsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class GradientStrokeEffect implements IShaderEffect {
    private final String effectName = "gradientStroke";
    private GradientStrokeLineParams params = new GradientStrokeLineParams();

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void appendConstants(StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        IShaderEffect.DefaultImpls.appendConstants(this, sb, shaderBuildContext);
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void appendHeaderUniforms(StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        sb.append("uniform float u_edgeArray[16];");
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void appendMainAfterPublicMainMethod(StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        BlurDrawableShaderStrokeStringKt.appendGradientStrokeMainMethodHeadString(sb);
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void appendMainBeforePublicMainMethod(StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        IShaderEffect.DefaultImpls.appendMainBeforePublicMainMethod(this, sb, shaderBuildContext);
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void appendMainTail(StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        IShaderEffect.DefaultImpls.appendMainTail(this, sb, shaderBuildContext);
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void appendMethodDefinitions(StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        BlurDrawableShaderStrokeStringKt.appendGradientStrokeMethodString(sb, EdgeType.OVERLAY);
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void appendStructs(StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        IShaderEffect.DefaultImpls.appendStructs(this, sb, shaderBuildContext);
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void copyFrom(IShaderEffect iShaderEffect) {
        GradientStrokeEffect gradientStrokeEffect = iShaderEffect instanceof GradientStrokeEffect ? (GradientStrokeEffect) iShaderEffect : null;
        if (gradientStrokeEffect != null) {
            this.params.copyFrom(gradientStrokeEffect.params);
        }
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public IShaderEffect createCopy() {
        GradientStrokeEffect gradientStrokeEffect = new GradientStrokeEffect();
        gradientStrokeEffect.params.copyFrom(this.params);
        return gradientStrokeEffect;
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public String getEffectName() {
        return this.effectName;
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public int getOrder() {
        return 200;
    }

    public final GradientStrokeLineParams getParams() {
        return this.params;
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public Object getStructuralKey() {
        if (this.params.isValid()) {
            return Boolean.TRUE;
        }
        return null;
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public Object getUniformStateKey() {
        if (!this.params.isValid()) {
            return null;
        }
        GradientStrokeLineParams gradientStrokeLineParams = new GradientStrokeLineParams();
        gradientStrokeLineParams.copyFrom(this.params);
        return gradientStrokeLineParams;
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public final boolean isEnabled() {
        return this.params.isValid();
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void pushUniforms(RuntimeShader runtimeShader) {
        if (this.params.isValid()) {
            GradientStrokeLineParamsKt.setGradientStrokeLineUniform(runtimeShader, this.params);
        }
    }

    public final void updateParams(GradientStrokeLineParams gradientStrokeLineParams) {
        this.params.copyFrom(gradientStrokeLineParams);
    }
}
