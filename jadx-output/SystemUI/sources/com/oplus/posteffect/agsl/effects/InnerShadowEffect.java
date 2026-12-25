package com.oplus.posteffect.agsl.effects;

import android.graphics.RuntimeShader;
import com.oplus.posteffect.agsl.BlurDrawableShaderInnerShadowStringKt;
import com.oplus.posteffect.agsl.effects.IShaderEffect;
import com.oplus.posteffect.params.InnerShadowParams;
import com.oplus.posteffect.params.InnerShadowParamsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class InnerShadowEffect implements IShaderEffect {
    private final String effectName = "innerShadow";
    private InnerShadowParams params = new InnerShadowParams();

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void appendConstants(StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        IShaderEffect.DefaultImpls.appendConstants(this, sb, shaderBuildContext);
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void appendHeaderUniforms(StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        sb.append("uniform float[16] u_shadowArray;");
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void appendMainAfterPublicMainMethod(StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        BlurDrawableShaderInnerShadowStringKt.appendInnerShadowMainMethodString(sb);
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
        BlurDrawableShaderInnerShadowStringKt.appendInnerShadowMethodString(sb, shaderBuildContext.getCornerType());
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void appendStructs(StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        IShaderEffect.DefaultImpls.appendStructs(this, sb, shaderBuildContext);
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void copyFrom(IShaderEffect iShaderEffect) {
        InnerShadowEffect innerShadowEffect = iShaderEffect instanceof InnerShadowEffect ? (InnerShadowEffect) iShaderEffect : null;
        if (innerShadowEffect != null) {
            this.params.copyFrom(innerShadowEffect.params);
        }
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public IShaderEffect createCopy() {
        InnerShadowEffect innerShadowEffect = new InnerShadowEffect();
        innerShadowEffect.params.copyFrom(this.params);
        return innerShadowEffect;
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public String getEffectName() {
        return this.effectName;
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public int getOrder() {
        return 300;
    }

    public final InnerShadowParams getParams() {
        return this.params;
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public Object getStructuralKey() {
        if (isEnabled()) {
            return Boolean.TRUE;
        }
        return null;
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public Object getUniformStateKey() {
        if (!isEnabled()) {
            return null;
        }
        InnerShadowParams innerShadowParams = new InnerShadowParams();
        innerShadowParams.copyFrom(this.params);
        return innerShadowParams;
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public final boolean isEnabled() {
        InnerShadowParams innerShadowParams = this.params;
        if (innerShadowParams.offsetShadowMaxAlpha > 0.0f || innerShadowParams.noOffsetShadowAlpha > 0.0f || innerShadowParams.offsetShadowMinAlpha > 0.0f) {
            return innerShadowParams.offsetShadowRange > 0.0f || innerShadowParams.noOffsetShadowRange > 0.0f;
        }
        return false;
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void pushUniforms(RuntimeShader runtimeShader) {
        if (isEnabled()) {
            InnerShadowParamsKt.setInnerShadowUniform(runtimeShader, this.params);
        }
    }

    public final void updateParams(InnerShadowParams innerShadowParams) {
        this.params.copyFrom(innerShadowParams);
    }
}
