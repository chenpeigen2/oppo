package com.coui.appcompat.spotlight;

import android.graphics.RuntimeShader;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SpotLightShader implements ISpotLightEffect {
    public static final Companion Companion = new Companion();
    private static final String LIGHTING_PARAMS = "u_lightingParams";
    private static final String LIGHT_COLOR_AND_AMBIENT = "u_lightColorAndAmbient";
    private static final String LIGHT_POS_AND_HEIGHT = "u_lightPosAndHeight";
    private static final String RESOLUTION = "resolution";
    private static final String TAG = "SpotLightShader";
    public float mDitherN;
    public float mIntensity;
    public float mNoiseExp;
    private final RuntimeShader mShader = new RuntimeShader("\n        // ═════════════════════════════════════════════════════════════════════════════════\n        // UNIFORMS - Vec4 打包优化\n        // ═════════════════════════════════════════════════════════════════════════════════\n\n        // Group 1: 光源位置、半径和强度 (lightPos.x, lightPos.y, lightRadius, intensity)\n        // 动画时只更新这个 vec4（位置、半径、强度都会变化）\n        uniform vec4 u_lightPosAndHeight;\n\n        // Group 2: 光源颜色和环境光 (lightColor.r, lightColor.g, lightColor.b, ambientStrength)\n        uniform vec4 u_lightColorAndAmbient;\n\n        // Group 3: 光照与效果参数 (diffuseStrength, lightHeight, noise_exp, ditherN)\n        uniform vec4 u_lightingParams;\n\n        // Group 4: 分辨率（保持 vec2）\n        uniform vec2 resolution;\n        float luminance(vec3 c) { return dot(c, vec3(0.299, 0.587, 0.114)); }\n\n        float max3(vec3 v) { return max(max(v.r, v.g), v.b); }\n\n        // 简化的噪声函数\n        float noise(vec2 p) {\n            return fract(sin(dot(p, vec2(127.1, 311.7))) * 43758.5453);\n        }\n\n        float softLight(float A, float B) {\n            float l = B - (1.0 - 2.0 * A) * B * (1.0 - B);\n            float h = B + (2.0 * A - 1.0) * (sqrt(B) - B);\n            return mix(l, h, step(0.5, A));\n        }\n\n        // 优化的 dither 函数（保留原始双哈希算法）\n        float dither(vec2 coord, float ditherN) {\n            float n1 = fract(sin(dot(coord, vec2(12.9898, 78.233))) * 43758.5453);\n            float n2 = fract(sin(dot(coord + vec2(1.0), vec2(12.9898, 78.233))) * 43758.5453);\n            return (n1 + n2 - 1.0) * ditherN / 255.0;  // 范围 [-1/255, +1/255]\n        }\n\n        // ═════════════════════════════════════════════════════════════════════════════════\n        // MAIN SHADER - 完全内联优化\n        // ═════════════════════════════════════════════════════════════════════════════════\n        half4 main(float2 fragCoord) {\n            // ─────────────────────────────────────────────────────────────────────────────\n            // 1. 提取 uniform 参数（减少重复访问）\n            // ─────────────────────────────────────────────────────────────────────────────\n            float2 lightP = u_lightPosAndHeight.xy;\n            float radius = u_lightPosAndHeight.z;\n            float intensity = u_lightPosAndHeight.w;\n\n            vec3 lightCol = u_lightColorAndAmbient.rgb;\n            float ambientStr = u_lightColorAndAmbient.w;\n\n            float diffuseStr = u_lightingParams.x;\n            float lightH = u_lightingParams.y;\n            float noise_exp = u_lightingParams.z;\n            float ditherN = u_lightingParams.w;\n\n            const float lightIntensity = 1.5;\n\n            // ─────────────────────────────────────────────────────────────────────────────\n            // 2. 距离计算和提前退出优化（避免 sqrt）\n            // ─────────────────────────────────────────────────────────────────────────────\n            vec2 delta = fragCoord - lightP;\n            vec3 L = vec3(delta, lightH);\n            float dist = length(L);\n            L = normalize(L);\n\n            vec3 N = vec3(0.0, 0.0, 1.0);\n            float diff = max(dot(N, L), 0.0);\n            vec3 lighting = (ambientStr + diffuseStr * diff) * lightCol;\n\n            if(dist >= radius) {\n                return half4(0.0, 0.0, 0.0, 0.0);\n            }\n\n            float att = smoothstep(1.0, 0.0, dist / radius) * step(dist, radius);\n\n            lighting *= att * lightIntensity * intensity;\n            float alpha = clamp(luminance(lighting), 0.0, 1.0);\n\n            // 后处理总开关（step 替代提前返回分支，避免 warp divergence）\n            float postOn = max(step(0.001, noise_exp), step(0.001, ditherN));\n            vec3 postLighting = lighting;\n            float postAlpha = alpha;\n\n            // 噪声处理（step 替代分支）\n            float noiseOn = step(0.001, noise_exp);\n            vec2 uv_pos = fragCoord * 9.259e-4;  // 1.0 / 1080.0 预计算\n            float n = clamp((noise(uv_pos) - 0.5) * noise_exp + 0.5, 0.0, 1.0);\n            float mask = max3(postLighting);\n            float fadeAlpha = clamp(softLight(n, mask), 0.0, 1.0);\n            float noiseDelta = clamp(abs(fadeAlpha - mask), 0.0, 1.0);\n            postLighting += vec3(noiseDelta) * noiseOn;\n\n            // 抖动处理（step + mix 替代分支）\n            float ditherOn = step(0.001, ditherN);\n            float d = dither(fragCoord, ditherN);\n            postLighting += vec3(d) * ditherOn;\n            postAlpha = mix(postAlpha, clamp(postAlpha + d, 0.0, 1.0), ditherOn);\n\n            lighting = mix(lighting, postLighting, postOn);\n            alpha = mix(alpha, postAlpha, postOn);\n\n            return half4(lighting, alpha);\n        }\n    ");
    private final float[] mResolution = {200.0f, 200.0f};
    private final float[] mLightColor = {1.0f, 1.0f, 1.0f};
    private final float[] mLightPos = {0.5f, 0.5f};
    public float mLightHeight = 200.0f;
    public float mAmbientStrength = 0.1f;
    public float mDiffuseStrength = 0.5f;
    public float mLightRadius = 200.0f;
    public final float mLevel = 1.0f;
    public boolean mResolutionDirty = true;
    public boolean mLightPosAndHeightDirty = true;
    public boolean mLightColorAndAmbientDirty = true;
    public boolean mLightingParamsDirty = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public SpotLightShader() {
        flushIfDirty();
    }

    public final void flushIfDirty() {
        if (this.mResolutionDirty) {
            RuntimeShader runtimeShader = this.mShader;
            float[] fArr = this.mResolution;
            runtimeShader.setFloatUniform(RESOLUTION, fArr[0], fArr[1]);
            this.mResolutionDirty = false;
            this.mLightPosAndHeightDirty = true;
        }
        if (this.mLightPosAndHeightDirty) {
            RuntimeShader runtimeShader2 = this.mShader;
            float[] fArr2 = this.mLightPos;
            float f = fArr2[0];
            float[] fArr3 = this.mResolution;
            float f2 = f * fArr3[0];
            float f3 = fArr2[1] * fArr3[1];
            float f4 = this.mLightRadius;
            float f5 = this.mLevel;
            runtimeShader2.setFloatUniform(LIGHT_POS_AND_HEIGHT, f2, f3, f4 * f5, this.mIntensity * f5);
            this.mLightPosAndHeightDirty = false;
        }
        if (this.mLightColorAndAmbientDirty) {
            RuntimeShader runtimeShader3 = this.mShader;
            float[] fArr4 = this.mLightColor;
            runtimeShader3.setFloatUniform(LIGHT_COLOR_AND_AMBIENT, fArr4[0], fArr4[1], fArr4[2], this.mAmbientStrength);
            this.mLightColorAndAmbientDirty = false;
        }
        if (this.mLightingParamsDirty) {
            this.mShader.setFloatUniform(LIGHTING_PARAMS, this.mDiffuseStrength, this.mLightHeight, this.mNoiseExp, this.mDitherN);
            this.mLightingParamsDirty = false;
        }
    }

    public final RuntimeShader getRuntimeShader() {
        flushIfDirty();
        return this.mShader;
    }

    @Override // com.coui.appcompat.spotlight.ISpotLightEffect
    public ISpotLightEffect setAmbientStrength(float f) {
        this.mAmbientStrength = f;
        this.mLightColorAndAmbientDirty = true;
        return this;
    }

    @Override // com.coui.appcompat.spotlight.ISpotLightEffect
    public ISpotLightEffect setDiffuseStrength(float f) {
        this.mDiffuseStrength = f;
        this.mLightingParamsDirty = true;
        return this;
    }

    public final ISpotLightEffect setDitherN(float f) {
        this.mDitherN = f;
        this.mLightingParamsDirty = true;
        return this;
    }

    @Override // com.coui.appcompat.spotlight.ISpotLightEffect
    @Deprecated
    public ISpotLightEffect setEnableHDR(boolean z) {
        return this;
    }

    @Override // com.coui.appcompat.spotlight.ISpotLightEffect
    @Deprecated
    public ISpotLightEffect setFalloffExponent(float f) {
        return this;
    }

    @Override // com.coui.appcompat.spotlight.ISpotLightEffect
    @Deprecated
    public ISpotLightEffect setFalloffType(float f) {
        return this;
    }

    @Override // com.coui.appcompat.spotlight.ISpotLightEffect
    public ISpotLightEffect setIntensity(float f) {
        this.mIntensity = f;
        this.mLightPosAndHeightDirty = true;
        return this;
    }

    @Override // com.coui.appcompat.spotlight.ISpotLightEffect
    public ISpotLightEffect setLightColor(float f, float f2, float f3) {
        float[] fArr = this.mLightColor;
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
        this.mLightColorAndAmbientDirty = true;
        return this;
    }

    @Override // com.coui.appcompat.spotlight.ISpotLightEffect
    public ISpotLightEffect setLightHeight(float f) {
        this.mLightHeight = f;
        this.mLightingParamsDirty = true;
        return this;
    }

    @Override // com.coui.appcompat.spotlight.ISpotLightEffect
    @Deprecated
    public ISpotLightEffect setLightIntensity(float f) {
        return this;
    }

    @Override // com.coui.appcompat.spotlight.ISpotLightEffect
    public ISpotLightEffect setLightPosition(float f, float f2) {
        float[] fArr = this.mLightPos;
        fArr[0] = f;
        fArr[1] = f2;
        this.mLightPosAndHeightDirty = true;
        return this;
    }

    @Override // com.coui.appcompat.spotlight.ISpotLightEffect
    public ISpotLightEffect setLightRadius(float f) {
        this.mLightRadius = f;
        this.mLightPosAndHeightDirty = true;
        return this;
    }

    public final ISpotLightEffect setNoiseExp(float f) {
        this.mNoiseExp = f;
        this.mLightingParamsDirty = true;
        return this;
    }

    @Override // com.coui.appcompat.spotlight.ISpotLightEffect
    public ISpotLightEffect setResolution(float f, float f2) {
        float[] fArr = this.mResolution;
        fArr[0] = f;
        fArr[1] = f2;
        this.mResolutionDirty = true;
        this.mLightPosAndHeightDirty = true;
        return this;
    }

    @Override // com.coui.appcompat.spotlight.ISpotLightEffect
    @Deprecated
    public ISpotLightEffect setShininess(float f) {
        return this;
    }

    @Override // com.coui.appcompat.spotlight.ISpotLightEffect
    @Deprecated
    public ISpotLightEffect setSpecularStrength(float f) {
        return this;
    }
}
