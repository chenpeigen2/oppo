package com.coui.appcompat.seekbar.shader;

import android.graphics.RuntimeShader;
import com.oplus.effectengine.blur.BlurConstantsKt;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ConicLightShaderParams implements BaseShaderInterface {
    private static final String AGSL_CODE = "\n         // @Vec2(u_resolution, 1.0) = [800, 600]\n         uniform float2 u_resolution;\n \n         // @Vec3(u_startColor, 0.01) = [1.0, 1.0, 1.0]\n         uniform float3 u_startColor;\n         // @Vec3(u_endColor, 0.01) = [1.0, 1.0, 1.0]\n         uniform float3 u_endColor;\n \n         // Group 1: Progress & Height Parameters\n         // @Vec4(u_progressHeightParams) = [process, rectWidth, height, heightFalloff]\n         uniform float4 u_progressHeightParams;\n \n         // Group 2: Basic Parameters\n         // @Vec4(u_basicParams) = [density, alpha, anti, threshold]\n         uniform float4 u_basicParams;\n \n         // Group 3: Alpha & Spot Parameters\n         // @Vec4(u_alphaParams) = [alpha1, alpha2, w0, spotRadius]\n         uniform float4 u_alphaParams;\n \n         // Group 4: Cone & Falloff Parameters\n         // @Vec4(u_coneParams) = [coneK, second_coneK, axialFalloff, radialFalloff]\n         uniform float4 u_coneParams;\n \n         // Group 5: Misc Parameters\n         // @Vec4(u_miscParams) = [lightBlendMode, is_RTL, reserved, reserved]\n         uniform float4 u_miscParams;\n \n         const float TO_POINT = 0.003921;  // 1.0 / 255.0\n \n         float3 blendPlusLighter(float3 base, float3 blend) {\n             return min(float3(1.0), base + blend);\n         }\n         float4 getBloom(float2 q, float coneK, float alpha1, float2 fragCoord) {\n             // 4. 光轴距离和圆形衰减计算（提前计算共用值）\n             float u_height = u_progressHeightParams.z;\n             float u_heightFalloff = u_progressHeightParams.w;\n             float u_alpha = u_basicParams.y;\n             float w0 = u_alphaParams.z;\n             float u_spotRadius = u_alphaParams.w;\n             float radialFalloff = u_coneParams.w;\n             float axialFalloff = u_coneParams.z;\n             float u_rectWidth = u_progressHeightParams.y;\n             float u_process = u_progressHeightParams.x;\n \n             float xp = max(-q.x, 0.0);\n             float feather = u_spotRadius;\n             float w0_px = w0 * feather;\n \n             // 5. 光锥宽度（去除不必要的 step + mix 分支）\n             float wCone = coneK * xp + w0_px;\n             float w = mix(w0_px, wCone, step(0.0, xp));  // 简化条件分支\n \n             // 6. 边缘遮罩\n             float abs_y = abs(q.y);\n             float d = abs_y - w;\n             float edgeMask = 1.0 - smoothstep(0.0, feather * 2.0, d);\n \n             // 7. 径向衰减（合并除法和 exp）\n             float rNorm = abs_y / (w + 1e-4);\n             float radial = exp(-radialFalloff * rNorm * rNorm);\n \n             // 轴向衰减（基于像素距离，使用 spotRadius 归一化）\n             float xpNorm = xp / feather;  // 归一化到 0-1 范围\n             float axial = exp(-axialFalloff * xpNorm);\n \n             // 8. 高度衰减（预计算公共部分）\n             // float2 lightCenter = float2(u_rectWidth * u_process + feather * 0.5, u_resolution.y * 0.5);   // check it\n             // float circDist = length(fragCoord - lightCenter);\n \n             // float circFactor = circDist / (feather * u_height + 1e-4);\n             // float heightAttenuation = exp(-u_heightFalloff * circFactor * circFactor);\n \n             float maxHeight = feather * u_height;\n             float heightFactor = clamp(xp / (maxHeight + 1e-4), 0.0, 1.0);\n             float heightAttenuation = 1.0 - pow(heightFactor, u_heightFalloff);\n             float cond = step(maxHeight, xp);\n             float overDistance = (xp - maxHeight) / feather * cond;\n             heightAttenuation *= exp(-overDistance * 3.0);\n \n             // 9. 强度计算（合并多次乘法）\n             float intensity = edgeMask * radial * heightAttenuation * axial;\n             intensity *= smoothstep(0.0, 0.03 * feather, xp);\n \n             float3 glowColor = mix(u_startColor, u_endColor, heightFactor) * TO_POINT;\n             return half4(glowColor* intensity, intensity * alpha1 * u_alpha);\n         }\n \n         float max3(float3 v) {\n             return max(max(v.r, v.g), v.b);\n         }\n \n           // 给 BlendMode.PLUS 使用：保留光能量，同时保证 rgb <= alpha\n         float4 premulForAdditiveBlend(float4 c) {\n             c.rgb = clamp(c.rgb, 0.0, 1.0);\n             c.a = clamp(max(c.a, max3(c.rgb)), 0.0, 1.0);\n             return c;\n         }\n \n         half4 main(float2 fragCoord) {\n             // 1. 提前读取所有 uniform，减少重复访问\n             float u_process = u_progressHeightParams.x;\n             float u_rectWidth = u_progressHeightParams.y;\n \n             float u_alpha1 = u_alphaParams.x;\n             float u_alpha2 = u_alphaParams.y;\n \n             float coneK = u_coneParams.x;\n             float second_coneK = u_coneParams.y;\n \n             float u_lightBlendMode = u_miscParams.x;\n             float is_RTL = u_miscParams.y;\n \n             // 2. 计算像素坐标和光源位置\n             float2 pixelPos = fragCoord - u_resolution * 0.5;\n             float spotX = (u_process - 0.5) * u_rectWidth;\n             float2 q = pixelPos - float2(spotX, 0.0);\n \n             // 3. RTL 处理：合并到一次计算\n             q.x *= 1.0 - 2.0 * is_RTL;  // 替代 mix(q.x, -q.x, is_RTL)\n \n \n             float4 blend_color = float4(0.0);\n             float4 bloom_color = getBloom(q, coneK, u_alpha1, fragCoord);\n             // vec4 bloom_color2 = bloom_color;\n             float4 bloom_color2 = getBloom(q, second_coneK, u_alpha2, fragCoord);\n \n             float4 base = bloom_color;\n             float4 blend = bloom_color2;\n             blend_color.rgb = blendPlusLighter(base.rgb, blend.rgb);\n             blend_color.a = base.a * (1.0 - blend.a) + blend.a;\n \n             float percent = abs(blend.a - base.a) / blend_color.a;\n             float mix_bg = step(blend.a, base.a) * percent;\n             float mix_fg = step(base.a, blend.a) * percent;\n             blend_color.rgb = mix(blend_color.rgb, base.rgb, mix_bg);\n             blend_color.rgb = mix(blend_color.rgb, blend.rgb, mix_fg);\n \n             float4 final_color = mix(blend_color, float4(0.0), step(0.0,q.x));\n \n             // premultiplied alpha\n             return premulForAdditiveBlend(final_color);\n         }\n         ";
    public static final Companion Companion = new Companion();
    public float isRTL;
    private final RuntimeShader runtimeShader = new RuntimeShader(AGSL_CODE);
    private float[] resolution = {800.0f, 600.0f};
    public boolean dirtyResolution = true;
    public float density = 3.0f;
    public float alpha = 0.1f;
    public float anti = 2.0f;
    public float threshold = 0.5f;
    public boolean dirtyBasicParams = true;
    public float process = 0.5f;
    public float rectWidth = 624.0f;
    public float height = 1.0f;
    public float heightFalloff = 1.0f;
    public boolean dirtyProgressHeightParams = true;
    public float alpha1 = 1.0f;
    public float alpha2 = 1.0f;
    public float w0Value = 0.001f;
    public float spotRadius = 600.0f;
    public boolean dirtyAlphaParams = true;
    private float[] startColor = {255.0f, 255.0f, 255.0f};
    public boolean dirtyStartColor = true;
    private float[] endColor = {255.0f, 255.0f, 255.0f};
    public boolean dirtyEndColor = true;
    public float coneKValue = 0.31f;
    public float secondConeK = 0.31f;
    public float axialFalloffValue = 1.05f;
    public float radialFalloffValue = 1.25f;
    public boolean dirtyConeParams = true;
    public float lightBlendMode = 1.0f;
    public boolean dirtyMiscParams = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ConicLightShaderParams() {
        flushIfDirty(true);
    }

    public final void flushIfDirty(boolean z) {
        if (z || this.dirtyResolution) {
            RuntimeShader runtimeShader = getRuntimeShader();
            float[] fArr = this.resolution;
            runtimeShader.setFloatUniform(BlurConstantsKt.UNIFORM_TEXTURE_RESOLUTION, fArr[0], fArr[1]);
            this.dirtyResolution = false;
        }
        if (z || this.dirtyStartColor) {
            RuntimeShader runtimeShader2 = getRuntimeShader();
            float[] fArr2 = this.startColor;
            runtimeShader2.setFloatUniform("u_startColor", fArr2[0], fArr2[1], fArr2[2]);
            this.dirtyStartColor = false;
        }
        if (z || this.dirtyEndColor) {
            RuntimeShader runtimeShader3 = getRuntimeShader();
            float[] fArr3 = this.endColor;
            runtimeShader3.setFloatUniform("u_endColor", fArr3[0], fArr3[1], fArr3[2]);
            this.dirtyEndColor = false;
        }
        if (z || this.dirtyProgressHeightParams) {
            getRuntimeShader().setFloatUniform("u_progressHeightParams", this.process, this.rectWidth, this.height, this.heightFalloff);
            this.dirtyProgressHeightParams = false;
        }
        if (z || this.dirtyBasicParams) {
            getRuntimeShader().setFloatUniform("u_basicParams", this.density, this.alpha, this.anti, this.threshold);
            this.dirtyBasicParams = false;
        }
        if (z || this.dirtyAlphaParams) {
            getRuntimeShader().setFloatUniform("u_alphaParams", this.alpha1, this.alpha2, this.w0Value, this.spotRadius);
            this.dirtyAlphaParams = false;
        }
        if (z || this.dirtyConeParams) {
            getRuntimeShader().setFloatUniform("u_coneParams", this.coneKValue, this.secondConeK, this.axialFalloffValue, this.radialFalloffValue);
            this.dirtyConeParams = false;
        }
        if (z || this.dirtyMiscParams) {
            getRuntimeShader().setFloatUniform("u_miscParams", this.lightBlendMode, this.isRTL, 0.0f, 0.0f);
            this.dirtyMiscParams = false;
        }
    }

    public final float getAlpha1() {
        return this.alpha1;
    }

    public final float getAlpha2() {
        return this.alpha2;
    }

    public final float getAxialFalloff() {
        return this.axialFalloffValue;
    }

    public final float getConeK() {
        return this.coneKValue;
    }

    public final float getHeight() {
        return this.height;
    }

    public final float getHeightFalloff() {
        return this.heightFalloff;
    }

    public final float getLightBlendMode() {
        return this.lightBlendMode;
    }

    public final float getProcess() {
        return this.process;
    }

    public final float getRadialFalloff() {
        return this.radialFalloffValue;
    }

    @Override // com.coui.appcompat.seekbar.shader.BaseShaderInterface
    public RuntimeShader getRuntimeShader() {
        return this.runtimeShader;
    }

    public final float getSecondConeK() {
        return this.secondConeK;
    }

    public final float getSpotRadius() {
        return this.spotRadius;
    }

    public final float getThreshold() {
        return this.threshold;
    }

    public final float[] getUniformArray(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != 272821202) {
            if (iHashCode != 1706058422) {
                if (iHashCode == 1706938923 && str.equals("u_startColor")) {
                    float[] fArr = this.startColor;
                    return Arrays.copyOf(fArr, fArr.length);
                }
            } else if (str.equals(BlurConstantsKt.UNIFORM_TEXTURE_RESOLUTION)) {
                float[] fArr2 = this.resolution;
                return Arrays.copyOf(fArr2, fArr2.length);
            }
        } else if (str.equals("u_endColor")) {
            float[] fArr3 = this.endColor;
            return Arrays.copyOf(fArr3, fArr3.length);
        }
        return new float[0];
    }

    public final float getW0() {
        return this.w0Value;
    }

    public final void setAlpha(float f) {
        this.alpha = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        this.dirtyBasicParams = true;
    }

    public final void setAlpha1(float f) {
        this.alpha1 = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        this.dirtyAlphaParams = true;
    }

    public final void setAlpha2(float f) {
        this.alpha2 = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        this.dirtyAlphaParams = true;
    }

    public final void setAnti(float f) {
        this.anti = RangesKt___RangesKt.coerceIn(f, 0.0f, 10.0f);
        this.dirtyBasicParams = true;
    }

    public final void setAxialFalloff(float f) {
        this.axialFalloffValue = RangesKt___RangesKt.coerceIn(f, 0.0f, 3.0f);
        this.dirtyConeParams = true;
    }

    public final void setConeK(float f) {
        this.coneKValue = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        this.dirtyConeParams = true;
    }

    public final void setDensity(float f) {
        this.density = RangesKt___RangesKt.coerceIn(f, 0.0f, 10.0f);
        this.dirtyBasicParams = true;
    }

    public final void setEndColor(float f, float f2, float f3) {
        this.endColor[0] = RangesKt___RangesKt.coerceIn(f, 0.0f, 255.0f);
        this.endColor[1] = RangesKt___RangesKt.coerceIn(f2, 0.0f, 255.0f);
        this.endColor[2] = RangesKt___RangesKt.coerceIn(f3, 0.0f, 255.0f);
        this.dirtyEndColor = true;
    }

    public final void setHeight(float f) {
        this.height = RangesKt___RangesKt.coerceIn(f, 0.0f, 2.0f);
        this.dirtyProgressHeightParams = true;
    }

    public final void setHeightFalloff(float f) {
        this.heightFalloff = RangesKt___RangesKt.coerceIn(f, 0.0f, 5.0f);
        this.dirtyProgressHeightParams = true;
    }

    public final void setLightBlendMode(int i) {
        this.lightBlendMode = RangesKt___RangesKt.coerceIn(i, 0, 5);
        this.dirtyMiscParams = true;
    }

    public final void setProcess(float f) {
        this.process = f;
        this.dirtyProgressHeightParams = true;
    }

    public final void setRadialFalloff(float f) {
        this.radialFalloffValue = RangesKt___RangesKt.coerceIn(f, 0.0f, 3.0f);
        this.dirtyConeParams = true;
    }

    public final void setRectWidth(float f) {
        this.rectWidth = Math.max(1.0f, f);
        this.dirtyProgressHeightParams = true;
    }

    public final void setResolution(float f, float f2) {
        float[] fArr = this.resolution;
        fArr[0] = f;
        fArr[1] = f2;
        this.dirtyResolution = true;
    }

    public final void setRtl(float f) {
        this.isRTL = f;
        this.dirtyMiscParams = true;
    }

    public final void setSecondConeK(float f) {
        this.secondConeK = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        this.dirtyConeParams = true;
    }

    public final void setSpotRadius(float f) {
        this.spotRadius = RangesKt___RangesKt.coerceIn(f, 10.0f, 2000.0f);
        this.dirtyAlphaParams = true;
    }

    public final void setStartColor(float f, float f2, float f3) {
        this.startColor[0] = RangesKt___RangesKt.coerceIn(f, 0.0f, 255.0f);
        this.startColor[1] = RangesKt___RangesKt.coerceIn(f2, 0.0f, 255.0f);
        this.startColor[2] = RangesKt___RangesKt.coerceIn(f3, 0.0f, 255.0f);
        this.dirtyStartColor = true;
    }

    public final void setThreshold(float f) {
        this.threshold = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        this.dirtyBasicParams = true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public final void setUniformByName(String str, float f) {
        switch (str.hashCode()) {
            case -2132617688:
                if (str.equals("u_lightBlendMode")) {
                    setLightBlendMode((int) f);
                    break;
                }
                break;
            case -1665892701:
                if (str.equals("u_heightFalloff")) {
                    setHeightFalloff(f);
                    break;
                }
                break;
            case -1616265995:
                if (str.equals("radialFalloff")) {
                    setRadialFalloff(f);
                    break;
                }
                break;
            case -1402800354:
                if (str.equals("u_density")) {
                    setDensity(f);
                    break;
                }
                break;
            case -955909731:
                if (str.equals("u_alpha1")) {
                    setAlpha1(f);
                    break;
                }
                break;
            case -955909730:
                if (str.equals("u_alpha2")) {
                    setAlpha2(f);
                    break;
                }
                break;
            case -762179535:
                if (str.equals("u_height")) {
                    setHeight(f);
                    break;
                }
                break;
            case -723572460:
                if (str.equals("u_alpha")) {
                    setAlpha(f);
                    break;
                }
                break;
            case -376523267:
                if (str.equals("second_coneK")) {
                    setSecondConeK(f);
                    break;
                }
                break;
            case -194645442:
                if (str.equals("u_spotRadius")) {
                    setSpotRadius(f);
                    break;
                }
                break;
            case -166912264:
                if (str.equals("u_rectWidth")) {
                    setRectWidth(f);
                    break;
                }
                break;
            case 3737:
                if (str.equals("w0")) {
                    setW0(f);
                    break;
                }
                break;
            case 2045826:
                if (str.equals("Anti")) {
                    setAnti(f);
                    break;
                }
                break;
            case 94844296:
                if (str.equals("coneK")) {
                    setConeK(f);
                    break;
                }
                break;
            case 187616919:
                if (str.equals("axialFalloff")) {
                    setAxialFalloff(f);
                    break;
                }
                break;
            case 1029931173:
                if (str.equals("u_process")) {
                    setProcess(f);
                    break;
                }
                break;
            case 1470664993:
                if (str.equals("u_threshold")) {
                    setThreshold(f);
                    break;
                }
                break;
        }
    }

    public final void setW0(float f) {
        this.w0Value = RangesKt___RangesKt.coerceIn(f, 0.0f, 0.1f);
        this.dirtyAlphaParams = true;
    }

    public final void setUniformByName(String str, boolean z) {
        if (Intrinsics.areEqual(str, "is_RTL")) {
            setRtl(z ? 1.0f : 0.0f);
        }
    }

    public final void setUniformByName(String str, float[] fArr) {
        int iHashCode = str.hashCode();
        if (iHashCode == 272821202) {
            if (str.equals("u_endColor") && fArr.length >= 3) {
                setEndColor(fArr[0], fArr[1], fArr[2]);
                return;
            }
            return;
        }
        if (iHashCode != 1706058422) {
            if (iHashCode == 1706938923 && str.equals("u_startColor") && fArr.length >= 3) {
                setStartColor(fArr[0], fArr[1], fArr[2]);
                return;
            }
            return;
        }
        if (str.equals(BlurConstantsKt.UNIFORM_TEXTURE_RESOLUTION) && fArr.length >= 2) {
            setResolution(fArr[0], fArr[1]);
        }
    }
}
