package com.oplus.posteffect.agsl.effects;

import android.graphics.RuntimeShader;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IShaderEffect {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public abstract class DefaultImpls {
        public static void appendConstants(IShaderEffect iShaderEffect, StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        }

        public static void appendMainAfterPublicMainMethod(IShaderEffect iShaderEffect, StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        }

        public static void appendMainBeforePublicMainMethod(IShaderEffect iShaderEffect, StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        }

        public static void appendMainTail(IShaderEffect iShaderEffect, StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        }

        public static void appendStructs(IShaderEffect iShaderEffect, StringBuilder sb, ShaderBuildContext shaderBuildContext) {
        }

        public static Object getUniformStateKey(IShaderEffect iShaderEffect) {
            return null;
        }
    }

    void appendConstants(StringBuilder sb, ShaderBuildContext shaderBuildContext);

    void appendHeaderUniforms(StringBuilder sb, ShaderBuildContext shaderBuildContext);

    void appendMainAfterPublicMainMethod(StringBuilder sb, ShaderBuildContext shaderBuildContext);

    void appendMainBeforePublicMainMethod(StringBuilder sb, ShaderBuildContext shaderBuildContext);

    void appendMainTail(StringBuilder sb, ShaderBuildContext shaderBuildContext);

    void appendMethodDefinitions(StringBuilder sb, ShaderBuildContext shaderBuildContext);

    void appendStructs(StringBuilder sb, ShaderBuildContext shaderBuildContext);

    void copyFrom(IShaderEffect iShaderEffect);

    IShaderEffect createCopy();

    String getEffectName();

    int getOrder();

    Object getStructuralKey();

    Object getUniformStateKey();

    boolean isEnabled();

    void pushUniforms(RuntimeShader runtimeShader);
}
