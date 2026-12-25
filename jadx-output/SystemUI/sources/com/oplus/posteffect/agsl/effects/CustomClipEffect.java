package com.oplus.posteffect.agsl.effects;

import android.graphics.RuntimeShader;
import com.oplus.posteffect.agsl.effects.IShaderEffect;
import com.oplus.posteffect.params.ClipShaderParams;
import com.oplus.posteffect.params.CustomClip;
import com.oplus.posteffect.params.CustomClipParamsKt;
import kotlin.text.StringsKt__IndentKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CustomClipEffect implements IShaderEffect {
    public static final Companion Companion = new Companion();
    private final String effectName = "customClip";
    private CustomClip customClip = new CustomClip();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final int computeClipShaderHash(CustomClip customClip) {
            return customClip.getClipShader().getShaderInfo().hashCode() + ((customClip.getClipShader().getShaderMainMethod().hashCode() + ((customClip.getClipShader().getShaderMethodBody().hashCode() + (customClip.getClipShader().getShaderHeader().hashCode() * 31)) * 31)) * 31);
        }
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void appendConstants(StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        IShaderEffect.DefaultImpls.appendConstants(this, sb, shaderBuildContext);
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void appendHeaderUniforms(StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        sb.append("uniform int enable_clip_shape;\n");
        sb.append(StringsKt__IndentKt.trimIndent(this.customClip.getClipShader().getShaderHeader()));
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void appendMainAfterPublicMainMethod(StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        IShaderEffect.DefaultImpls.appendMainAfterPublicMainMethod(this, sb, shaderBuildContext);
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void appendMainBeforePublicMainMethod(StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        IShaderEffect.DefaultImpls.appendMainBeforePublicMainMethod(this, sb, shaderBuildContext);
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void appendMainTail(StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        sb.append(this.customClip.getClipShader().getShaderMainMethod());
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void appendMethodDefinitions(StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        sb.append(this.customClip.getClipShader().getShaderMethodBody());
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void appendStructs(StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        IShaderEffect.DefaultImpls.appendStructs(this, sb, shaderBuildContext);
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void copyFrom(IShaderEffect iShaderEffect) {
        CustomClipEffect customClipEffect = iShaderEffect instanceof CustomClipEffect ? (CustomClipEffect) iShaderEffect : null;
        if (customClipEffect != null) {
            this.customClip.copyFrom(customClipEffect.customClip);
        }
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public IShaderEffect createCopy() {
        CustomClipEffect customClipEffect = new CustomClipEffect();
        customClipEffect.customClip.copyFrom(this.customClip);
        return customClipEffect;
    }

    public final CustomClip getCustomClip() {
        return this.customClip;
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public String getEffectName() {
        return this.effectName;
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public int getOrder() {
        return 900;
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public Object getStructuralKey() {
        if (this.customClip.isValid()) {
            return Integer.valueOf(Companion.computeClipShaderHash(this.customClip));
        }
        return null;
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public Object getUniformStateKey() {
        if (!this.customClip.isValid()) {
            return null;
        }
        ClipShaderParams clipShaderParams = new ClipShaderParams();
        clipShaderParams.copyFrom(this.customClip.getClipShaderParams());
        return clipShaderParams;
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public final boolean isEnabled() {
        return this.customClip.isValid();
    }

    @Override // com.oplus.posteffect.agsl.effects.IShaderEffect
    public void pushUniforms(RuntimeShader runtimeShader) {
        if (this.customClip.isValid()) {
            CustomClipParamsKt.setCustomClipUniform(runtimeShader, this.customClip);
        }
    }

    public final void updateClip(CustomClip customClip) {
        this.customClip.copyFrom(customClip);
    }

    public final void updateClipParams(ClipShaderParams clipShaderParams) {
        this.customClip.getClipShaderParams().copyFrom(clipShaderParams);
    }
}
