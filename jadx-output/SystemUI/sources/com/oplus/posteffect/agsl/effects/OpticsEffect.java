package com.oplus.posteffect.agsl.effects;

import android.graphics.RuntimeShader;
import com.oplus.posteffect.agsl.BlurDrawableShaderOpticsStringKt;
import com.oplus.posteffect.agsl.effects.IShaderEffect;
import com.oplus.posteffect.params.OpticsParams;
import com.oplus.posteffect.params.OpticsParamsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OpticsEffect implements IShaderEffect {
    private final String effectName = "optics";
    private OpticsParams params = new OpticsParams();

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void appendConstants(StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        IShaderEffect.DefaultImpls.appendConstants(this, sb, shaderBuildContext);
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void appendHeaderUniforms(StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        if (shaderBuildContext.getEnableMetaBall()) {
            return;
        }
        sb.append("uniform float u_opticsArray[12];");
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void appendMainAfterPublicMainMethod(StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        if (shaderBuildContext.getEnableMetaBall()) {
            return;
        }
        BlurDrawableShaderOpticsStringKt.appendOpticsMainMethodString(sb);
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
        if (shaderBuildContext.getEnableMetaBall()) {
            return;
        }
        BlurDrawableShaderOpticsStringKt.appendOpticsMethodString(sb);
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void appendStructs(StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        IShaderEffect.DefaultImpls.appendStructs(this, sb, shaderBuildContext);
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void copyFrom(IShaderEffect iShaderEffect) {
        OpticsEffect opticsEffect = iShaderEffect instanceof OpticsEffect ? (OpticsEffect) iShaderEffect : null;
        if (opticsEffect != null) {
            this.params.copyFrom(opticsEffect.params);
        }
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public IShaderEffect createCopy() {
        OpticsEffect opticsEffect = new OpticsEffect();
        opticsEffect.params.copyFrom(this.params);
        return opticsEffect;
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public String getEffectName() {
        return this.effectName;
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public int getOrder() {
        return 400;
    }

    public final OpticsParams getParams() {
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
        OpticsParams opticsParams = new OpticsParams();
        opticsParams.copyFrom(this.params);
        return opticsParams;
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public final boolean isEnabled() {
        return this.params.alpha > 0.0f;
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void pushUniforms(RuntimeShader runtimeShader) {
        if (isEnabled()) {
            OpticsParamsKt.setOpticsUniform(runtimeShader, this.params);
        }
    }

    public final void updateParams(OpticsParams opticsParams) {
        this.params.copyFrom(opticsParams);
    }
}
